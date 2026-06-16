// Class 3 — Runs the MCQ exam with timer and auto submit

import java.util.Scanner;
import java.util.concurrent.atomic.AtomicBoolean;

public class Exam {

    private Question[] questions;
    private int[]      userAnswers;
    private Scanner    sc;

    // Timer settings — 2 minutes for 10 questions
    private static final int TIME_LIMIT_SECONDS = 120;

    public Exam(Scanner sc) {
        this.sc = sc;
        loadQuestions();
        this.userAnswers = new int[questions.length];
    }

    // ── Load Questions ─────────────────────────
    private void loadQuestions() {
        questions = new Question[] {
            new Question("What is Java?",
                new String[]{"A coffee brand", "A programming language", "An operating system", "A database"},
                2),
            new Question("Which keyword is used to create a class in Java?",
                new String[]{"define", "struct", "class", "object"},
                3),
            new Question("What does JVM stand for?",
                new String[]{"Java Virtual Machine", "Java Verified Module", "Java Visual Manager", "Java Value Method"},
                1),
            new Question("Which of these is NOT a Java data type?",
                new String[]{"int", "float", "real", "boolean"},
                3),
            new Question("What symbol is used for single line comments in Java?",
                new String[]{"#", "//", "/*", "--"},
                2),
            new Question("Which method is the entry point of a Java program?",
                new String[]{"start()", "run()", "main()", "init()"},
                3),
            new Question("What is the size of an int in Java?",
                new String[]{"8 bits", "16 bits", "32 bits", "64 bits"},
                3),
            new Question("Which of these is used to print output in Java?",
                new String[]{"print()", "echo()", "System.out.println()", "console.log()"},
                3),
            new Question("What does OOP stand for?",
                new String[]{"Object Oriented Programming", "Open Order Processing", "Online Object Protocol", "Optional Object Pattern"},
                1),
            new Question("Which keyword is used to inherit a class in Java?",
                new String[]{"implements", "extends", "inherits", "super"},
                2),
        };
    }

    // ── Start Exam ─────────────────────────────
    public void startExam() {
        System.out.println("========== ONLINE EXAMINATION ==========");
        System.out.println("  Total Questions : " + questions.length);
        System.out.println("  Time Limit      : " + (TIME_LIMIT_SECONDS / 60) + " minutes");
        System.out.println("  Each question   : 1 mark");
        System.out.println("  Type 0 to skip a question");
        System.out.println("=========================================");
        System.out.println();
        System.out.print("  Press Enter to START the exam...");
        sc.nextLine();
        System.out.println();

        // Start countdown timer in background
        AtomicBoolean timeUp = new AtomicBoolean(false);
        long startTime = System.currentTimeMillis();

        Thread timerThread = new Thread(() -> {
            try {
                Thread.sleep(TIME_LIMIT_SECONDS * 1000L);
                timeUp.set(true);
                System.out.println("\n\n  *** TIME IS UP! Exam auto-submitted. ***\n");
            } catch (InterruptedException e) {
                // Exam finished before timer
            }
        });
        timerThread.setDaemon(true);
        timerThread.start();

        // Go through each question
        for (int i = 0; i < questions.length; i++) {
            if (timeUp.get()) break;

            long elapsed   = (System.currentTimeMillis() - startTime) / 1000;
            long remaining = TIME_LIMIT_SECONDS - elapsed;
            System.out.println("  Time remaining: " + (remaining / 60) + "m " + (remaining % 60) + "s");

            questions[i].printQuestion(i + 1);
            System.out.print("     Your answer (1-4, or 0 to skip): ");

            if (timeUp.get()) break;

            try {
                int answer = Integer.parseInt(sc.nextLine().trim());
                if (answer >= 1 && answer <= 4) {
                    userAnswers[i] = answer;
                } else {
                    userAnswers[i] = 0; // skipped
                    if (answer != 0) System.out.println("  Invalid input — question skipped.");
                }
            } catch (NumberFormatException e) {
                userAnswers[i] = 0;
            }
            System.out.println();
        }

        timerThread.interrupt(); // Stop timer
        showResult();
    }

    // ── Show Result ────────────────────────────
    private void showResult() {
        int correct   = 0;
        int skipped   = 0;
        int incorrect = 0;

        for (int i = 0; i < questions.length; i++) {
            if (userAnswers[i] == 0) {
                skipped++;
            } else if (questions[i].isCorrect(userAnswers[i])) {
                correct++;
            } else {
                incorrect++;
            }
        }

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║               EXAM RESULT                   ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println("  Total Questions : " + questions.length);
        System.out.println("  Correct         : " + correct);
        System.out.println("  Incorrect       : " + incorrect);
        System.out.println("  Skipped         : " + skipped);
        System.out.println("  Score           : " + correct + " / " + questions.length);
        System.out.println();

        double percent = (correct * 100.0) / questions.length;
        System.out.printf("  Percentage      : %.1f%%%n", percent);

        if (percent >= 80) {
            System.out.println("  Grade           : A — Excellent!");
        } else if (percent >= 60) {
            System.out.println("  Grade           : B — Good job!");
        } else if (percent >= 40) {
            System.out.println("  Grade           : C — Keep practising!");
        } else {
            System.out.println("  Grade           : F — Please try again.");
        }

        System.out.println();
        System.out.println("  --- Answer Key ---");
        for (int i = 0; i < questions.length; i++) {
            String yourAnswer  = userAnswers[i] == 0 ? "Skipped"
                               : questions[i].getOptions()[userAnswers[i] - 1];
            String rightAnswer = questions[i].getOptions()[questions[i].getCorrectOption() - 1];
            String result      = questions[i].isCorrect(userAnswers[i]) ? "✔" : "✘";
            System.out.println("  Q" + (i + 1) + " " + result
                + "  Your answer: " + yourAnswer
                + "  |  Correct: " + rightAnswer);
        }
        System.out.println();
    }
}
