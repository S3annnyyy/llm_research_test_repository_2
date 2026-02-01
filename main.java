import java.util.List;

interface GradingStrategy {
    int calculateScore(Quiz quiz);
}

class MultipleChoiceQuestion {
    String correctAnswer;
    String studentAnswer;

    public MultipleChoiceQuestion(String correctAnswer, String studentAnswer) {
        this.correctAnswer = correctAnswer;
        this.studentAnswer = studentAnswer;
    }
}

class TrueFalseQuestion {
    boolean correctAnswer;
    boolean studentAnswer;

    public TrueFalseQuestion(boolean correctAnswer, boolean studentAnswer) {
        this.correctAnswer = correctAnswer;
        this.studentAnswer = studentAnswer;
    }
}

class EssayQuestion {
    int score;      // score awarded
    int maxScore;   // maximum possible score

    public EssayQuestion(int score, int maxScore) {
        this.score = score;
        this.maxScore = maxScore;
    }
}

class MultipleChoiceGrading implements GradingStrategy {
    public int calculateScore(Quiz quiz) {
        int score = 0;
        for (MultipleChoiceQuestion q : quiz.mcQuestions) {
            if (q.correctAnswer.equals(q.studentAnswer)) {
                score++;
            }
        }
        return score;
    }
}

class TrueFalseGrading implements GradingStrategy {
    public int calculateScore(Quiz quiz) {
        int score = 0;
        for (TrueFalseQuestion q : quiz.tfQuestions) {
            if (q.correctAnswer == q.studentAnswer) {
                score++;
            }
        }
        return score;
    }
}

class EssayGrading implements GradingStrategy {
    public int calculateScore(Quiz quiz) {
        int score = 0;
        for (EssayQuestion q : quiz.essayQuestions) {
            score += q.score;
        }
        return score;
    }
}

// ===================== CONTEXT CLASS =====================
class Quiz {
    GradingStrategy gradingStrategy;

    List<MultipleChoiceQuestion> mcQuestions;
    List<TrueFalseQuestion> tfQuestions;
    List<EssayQuestion> essayQuestions;

    public Quiz(
            GradingStrategy gradingStrategy,
            List<MultipleChoiceQuestion> mcQuestions,
            List<TrueFalseQuestion> tfQuestions,
            List<EssayQuestion> essayQuestions
    ) {
        this.gradingStrategy = gradingStrategy;
        this.mcQuestions = mcQuestions;
        this.tfQuestions = tfQuestions;
        this.essayQuestions = essayQuestions;
    }

    public int evaluate() {
        return gradingStrategy.calculateScore(this);
    }
}

public class Main {
    public static void main(String[] args) {

        Quiz mcQuiz = new Quiz(
                new MultipleChoiceGrading(),
                List.of(
                        new MultipleChoiceQuestion("A", "A"),
                        new MultipleChoiceQuestion("B", "C"),
                        new MultipleChoiceQuestion("D", "D")
                ),
                List.of(),
                List.of()
        );

        Quiz tfQuiz = new Quiz(
                new TrueFalseGrading(),
                List.of(),
                List.of(
                        new TrueFalseQuestion(true, true),
                        new TrueFalseQuestion(false, true)
                ),
                List.of()
        );

        Quiz essayQuiz = new Quiz(
                new EssayGrading(),
                List.of(),
                List.of(),
                List.of(
                        new EssayQuestion(8, 10),
                        new EssayQuestion(7, 10)
                )
        );

        System.out.println("MC Score: " + mcQuiz.evaluate());
        System.out.println("TF Score: " + tfQuiz.evaluate());
        System.out.println("Essay Score: " + essayQuiz.evaluate());
    }
}
