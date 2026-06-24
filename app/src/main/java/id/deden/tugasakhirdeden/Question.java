package id.deden.tugasakhirdeden;

public class Question {

    private int    id;
    private String category;   // MATH, BAHASA, IPA
    private String difficulty; // EASY, MEDIUM, HARD
    private String questionText;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String correctAnswer; // "A", "B", "C", atau "D"
    private String explanation;
    private String emojiHint;     // emoji sebagai visual hint (tunagrahita)

    public Question() {}

    public Question(int id, String category, String difficulty,
                    String questionText,
                    String optionA, String optionB,
                    String optionC, String optionD,
                    String correctAnswer, String explanation, String emojiHint) {
        this.id             = id;
        this.category       = category;
        this.difficulty     = difficulty;
        this.questionText   = questionText;
        this.optionA        = optionA;
        this.optionB        = optionB;
        this.optionC        = optionC;
        this.optionD        = optionD;
        this.correctAnswer  = correctAnswer;
        this.explanation    = explanation;
        this.emojiHint      = emojiHint;
    }

    // ── Getters ───────────────────────────────────────────────
    public int    getId()            { return id; }
    public String getCategory()      { return category; }
    public String getDifficulty()    { return difficulty; }
    public String getQuestionText()  { return questionText; }
    public String getOptionA()       { return optionA; }
    public String getOptionB()       { return optionB; }
    public String getOptionC()       { return optionC; }
    public String getOptionD()       { return optionD; }
    public String getCorrectAnswer() { return correctAnswer; }
    public String getExplanation()   { return explanation; }
    public String getEmojiHint()     { return emojiHint; }

    /** Ambil teks pilihan berdasarkan huruf A/B/C/D */
    public String getOptionByLetter(String letter) {
        switch (letter) {
            case "A": return optionA;
            case "B": return optionB;
            case "C": return optionC;
            case "D": return optionD;
            default:  return "";
        }
    }

    /** Apakah jawaban yang diberikan benar? */
    public boolean isCorrect(String answer) {
        return correctAnswer != null && correctAnswer.equalsIgnoreCase(answer);
    }
}
