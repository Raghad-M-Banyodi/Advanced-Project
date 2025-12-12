package decorator;

import core.Event;

public class EncryptDecorator extends TransformerDecorator {
    public EncryptDecorator(PayloadTransformer inner) { super(inner); }

    @Override
    public String transform(Event event, String data) {
        String result = inner.transform(event, data);
        if (event.isEncrypt()) {
            result = "ENC(" + result + ")";
        }
        return result;
    }
}
