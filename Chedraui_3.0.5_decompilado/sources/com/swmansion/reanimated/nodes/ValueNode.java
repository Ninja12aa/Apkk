package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.swmansion.reanimated.NodesManager;
import javax.annotation.Nullable;

/* loaded from: classes2.dex */
public class ValueNode extends Node {
    private Object mValue;

    public ValueNode(int nodeID, @Nullable ReadableMap config, NodesManager nodesManager) {
        super(nodeID, config, nodesManager);
        if (config == null || !config.hasKey("value")) {
            this.mValue = null;
            return;
        }
        ReadableType type = config.getType("value");
        if (type == ReadableType.String) {
            this.mValue = config.getString("value");
        } else if (type == ReadableType.Number) {
            this.mValue = Double.valueOf(config.getDouble("value"));
        } else {
            if (type == ReadableType.Null) {
                this.mValue = null;
                return;
            }
            throw new IllegalStateException("Not supported value type. Must be boolean, number or string");
        }
    }

    public void setValue(Object value) {
        this.mValue = value;
        forceUpdateMemoizedValue(value);
    }

    @Override // com.swmansion.reanimated.nodes.Node
    protected Object evaluate() {
        return this.mValue;
    }
}
