package counter;

public class WordProcessor implements Counter {

    private String text = "Default fallback text";

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

  
    public int countWords(String sentence) {
       
        if (sentence == null) {
            sentence = this.text;
        }
        
        if (sentence.trim().isEmpty()) {
            return 0;
        }
        
        String[] words = sentence.split(" ");
        return words.length;
    }

   
    public int countLetters(String sentence) {
       
        if (sentence == null) {
            sentence = this.text;
        }
        int letters = 0;
        for (int i = 0; i < sentence.length(); i++) {
            if (Character.isLetter(sentence.charAt(i))) {
                letters++;
            }
        }
        return letters;
    }

  
    public int getLength(String sentence) {
        
        if (sentence == null) {
            sentence = this.text;
        }
        return sentence.length();
    }
}

