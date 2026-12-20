package org.apache.commons.collections4.sequence;

/* loaded from: classes3.dex */
public class DeleteCommand<T> extends EditCommand<T> {
    public DeleteCommand(T t10) {
        super(t10);
    }

    @Override // org.apache.commons.collections4.sequence.EditCommand
    public void accept(CommandVisitor<T> commandVisitor) {
        commandVisitor.visitDeleteCommand(getObject());
    }
}
