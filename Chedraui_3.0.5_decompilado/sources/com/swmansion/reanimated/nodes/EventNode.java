package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.swmansion.reanimated.NodesManager;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

/* loaded from: classes2.dex */
public class EventNode extends Node implements RCTEventEmitter {
    private final List<EventMap> mMapping;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class EventMap {
        private final int nodeID;
        private final String[] path;

        public EventMap(ReadableArray eventPath) {
            int size = eventPath.size() - 1;
            this.path = new String[size];
            for (int i = 0; i < size; i++) {
                this.path[i] = eventPath.getString(i);
            }
            this.nodeID = eventPath.getInt(size);
        }

        public Double lookupValue(ReadableMap event) {
            int i = 0;
            while (event != null) {
                String[] strArr = this.path;
                if (i >= strArr.length - 1) {
                    break;
                }
                String str = strArr[i];
                event = event.hasKey(str) ? event.getMap(str) : null;
                i++;
            }
            if (event == null) {
                return null;
            }
            String str2 = this.path[r0.length - 1];
            if (event.hasKey(str2)) {
                return Double.valueOf(event.getDouble(str2));
            }
            return null;
        }
    }

    private static List<EventMap> processMapping(ReadableArray mapping) {
        int size = mapping.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new EventMap(mapping.getArray(i)));
        }
        return arrayList;
    }

    public EventNode(int nodeID, ReadableMap config, NodesManager nodesManager) {
        super(nodeID, config, nodesManager);
        this.mMapping = processMapping(config.getArray("argMapping"));
    }

    @Override // com.facebook.react.uimanager.events.RCTEventEmitter
    public void receiveEvent(int targetTag, String eventName, @Nullable WritableMap event) {
        if (event == null) {
            throw new IllegalArgumentException("Animated events must have event data.");
        }
        for (int i = 0; i < this.mMapping.size(); i++) {
            EventMap eventMap = this.mMapping.get(i);
            Double lookupValue = eventMap.lookupValue(event);
            if (lookupValue != null) {
                ((ValueNode) this.mNodesManager.findNodeById(eventMap.nodeID, ValueNode.class)).setValue(lookupValue);
            }
        }
    }

    @Override // com.facebook.react.uimanager.events.RCTEventEmitter
    public void receiveTouches(String eventName, WritableArray touches, WritableArray changedIndices) {
        throw new RuntimeException("receiveTouches is not support by animated events");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.reanimated.nodes.Node
    public Double evaluate() {
        return ZERO;
    }
}
