import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;

public class LimitarDigitos extends PlainDocument {
    private int quantidadeMaxima;
    
    public LimitarDigitos(int maxlen) {
        super();
        this.quantidadeMaxima = maxlen;
    }
    
    @Override
    public void insertString(int offset, String str, AttributeSet attr) throws BadLocationException {
        if (str == null) return;
        

        if (!str.matches("\\d*")) {
            return; 
        }
        
        int tamanho = (getLength() + str.length());
        if (tamanho <= quantidadeMaxima) {
            super.insertString(offset, str, attr);
        }
    }
}
