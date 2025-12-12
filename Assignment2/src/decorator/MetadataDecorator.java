package decorator;

import core.Event;

public class MetadataDecorator extends TransformerDecorator {
    public MetadataDecorator(PayloadTransformer inner) { super(inner); }

    @Override
    public String transform(Event event, String data) {
        String result = inner.transform(event, data);
        if (event.isAddMetadata()) {
            result = "META(" + event.getMetadata() + ")::" + result;
        }
        return result;
    }
}
