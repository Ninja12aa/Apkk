package com.google.common.graph;

import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public abstract class Traverser<N> {

    public enum InsertionOrder {
        FRONT { // from class: com.google.common.graph.Traverser.InsertionOrder.1
            @Override // com.google.common.graph.Traverser.InsertionOrder
            public <T> void insertInto(Deque<T> deque, T t10) {
                deque.addFirst(t10);
            }
        },
        BACK { // from class: com.google.common.graph.Traverser.InsertionOrder.2
            @Override // com.google.common.graph.Traverser.InsertionOrder
            public <T> void insertInto(Deque<T> deque, T t10) {
                deque.addLast(t10);
            }
        };

        /* synthetic */ InsertionOrder(b bVar) {
            this();
        }

        public abstract <T> void insertInto(Deque<T> deque, T t10);
    }

    private Traverser(a<N> aVar) {
        aVar.getClass();
    }

    public /* synthetic */ Traverser(a aVar, b bVar) {
        this(aVar);
    }
}
