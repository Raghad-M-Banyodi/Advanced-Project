package decorator;

import core.Event;

public class CompressDecorator extends TransformerDecorator {
    public CompressDecorator(PayloadTransformer inner) { super(inner); }

    @Override
    public String transform(Event event, String data) {
        String result = inner.transform(event, data);
        if (event.isCompress()) {
            result = "CMP(" + result + ")";
        }
        return result;
    }
}
