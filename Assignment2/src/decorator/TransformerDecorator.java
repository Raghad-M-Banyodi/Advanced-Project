package decorator;

public abstract class TransformerDecorator implements PayloadTransformer {
    protected final PayloadTransformer inner;

    protected TransformerDecorator(PayloadTransformer inner) {
        this.inner = inner;
    }
}
