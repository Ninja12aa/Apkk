package com.swmansion.reanimated.nodes;

import com.swmansion.reanimated.NodesManager;

/* loaded from: classes2.dex */
public class NoopNode extends ValueNode {
    @Override // com.swmansion.reanimated.nodes.Node
    public void addChild(Node child) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.reanimated.nodes.Node
    public void markUpdated() {
    }

    @Override // com.swmansion.reanimated.nodes.Node
    public void removeChild(Node child) {
    }

    @Override // com.swmansion.reanimated.nodes.ValueNode
    public void setValue(Object value) {
    }

    public NoopNode(NodesManager nodesManager) {
        super(-2, null, nodesManager);
    }
}
