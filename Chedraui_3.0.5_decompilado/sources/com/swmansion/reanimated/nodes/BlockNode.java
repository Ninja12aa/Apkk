package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.ReadableMap;
import com.swmansion.reanimated.NodesManager;
import com.swmansion.reanimated.Utils;

/* loaded from: classes2.dex */
public class BlockNode extends Node {
    private final int[] mBlock;

    public BlockNode(int nodeID, ReadableMap config, NodesManager nodesManager) {
        super(nodeID, config, nodesManager);
        this.mBlock = Utils.processIntArray(config.getArray("block"));
    }

    @Override // com.swmansion.reanimated.nodes.Node
    protected Object evaluate() {
        Object obj = null;
        for (int i = 0; i < this.mBlock.length; i++) {
            obj = this.mNodesManager.findNodeById(this.mBlock[i], Node.class).value();
        }
        return obj;
    }
}
