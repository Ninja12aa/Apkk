package androidx.compose.foundation.text;

import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* compiled from: KeyMapping.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u001f\u0010\u0004\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0000ø\u0001\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"defaultKeyMapping", "Landroidx/compose/foundation/text/KeyMapping;", "getDefaultKeyMapping", "()Landroidx/compose/foundation/text/KeyMapping;", "commonKeyMapping", "shortcutModifier", "Lkotlin/Function1;", "Landroidx/compose/ui/input/key/KeyEvent;", "", "foundation_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class KeyMappingKt {
    private static final KeyMapping defaultKeyMapping;

    public static final KeyMapping commonKeyMapping(final Function1<? super KeyEvent, Boolean> shortcutModifier) {
        Intrinsics.checkNotNullParameter(shortcutModifier, "shortcutModifier");
        return new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$commonKeyMapping$1
            @Override // androidx.compose.foundation.text.KeyMapping
            /* renamed from: map-ZmokQxo */
            public KeyCommand mo590mapZmokQxo(android.view.KeyEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (shortcutModifier.invoke(KeyEvent.m2607boximpl(event)).booleanValue() && KeyEvent_androidKt.m2630isShiftPressedZmokQxo(event)) {
                    if (Key.m2029equalsimpl0(KeyEvent_androidKt.m2624getKeyZmokQxo(event), MappedKeys.INSTANCE.m623getZEK5gGoQ())) {
                        return KeyCommand.REDO;
                    }
                    return null;
                }
                if (shortcutModifier.invoke(KeyEvent.m2607boximpl(event)).booleanValue()) {
                    long m2624getKeyZmokQxo = KeyEvent_androidKt.m2624getKeyZmokQxo(event);
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo, MappedKeys.INSTANCE.m605getCEK5gGoQ()) ? true : Key.m2029equalsimpl0(m2624getKeyZmokQxo, MappedKeys.INSTANCE.m614getInsertEK5gGoQ())) {
                        return KeyCommand.COPY;
                    }
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo, MappedKeys.INSTANCE.m621getVEK5gGoQ())) {
                        return KeyCommand.PASTE;
                    }
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo, MappedKeys.INSTANCE.m622getXEK5gGoQ())) {
                        return KeyCommand.CUT;
                    }
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo, MappedKeys.INSTANCE.m602getAEK5gGoQ())) {
                        return KeyCommand.SELECT_ALL;
                    }
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo, MappedKeys.INSTANCE.m623getZEK5gGoQ())) {
                        return KeyCommand.UNDO;
                    }
                    return null;
                }
                if (KeyEvent_androidKt.m2628isCtrlPressedZmokQxo(event)) {
                    return null;
                }
                if (KeyEvent_androidKt.m2630isShiftPressedZmokQxo(event)) {
                    long m2624getKeyZmokQxo2 = KeyEvent_androidKt.m2624getKeyZmokQxo(event);
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m609getDirectionLeftEK5gGoQ())) {
                        return KeyCommand.SELECT_LEFT_CHAR;
                    }
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m610getDirectionRightEK5gGoQ())) {
                        return KeyCommand.SELECT_RIGHT_CHAR;
                    }
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m611getDirectionUpEK5gGoQ())) {
                        return KeyCommand.SELECT_UP;
                    }
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m608getDirectionDownEK5gGoQ())) {
                        return KeyCommand.SELECT_DOWN;
                    }
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m618getPageUpEK5gGoQ())) {
                        return KeyCommand.SELECT_PAGE_UP;
                    }
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m617getPageDownEK5gGoQ())) {
                        return KeyCommand.SELECT_PAGE_DOWN;
                    }
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m616getMoveHomeEK5gGoQ())) {
                        return KeyCommand.SELECT_LINE_START;
                    }
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m615getMoveEndEK5gGoQ())) {
                        return KeyCommand.SELECT_LINE_END;
                    }
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m614getInsertEK5gGoQ())) {
                        return KeyCommand.PASTE;
                    }
                    return null;
                }
                long m2624getKeyZmokQxo3 = KeyEvent_androidKt.m2624getKeyZmokQxo(event);
                if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m609getDirectionLeftEK5gGoQ())) {
                    return KeyCommand.LEFT_CHAR;
                }
                if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m610getDirectionRightEK5gGoQ())) {
                    return KeyCommand.RIGHT_CHAR;
                }
                if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m611getDirectionUpEK5gGoQ())) {
                    return KeyCommand.UP;
                }
                if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m608getDirectionDownEK5gGoQ())) {
                    return KeyCommand.DOWN;
                }
                if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m618getPageUpEK5gGoQ())) {
                    return KeyCommand.PAGE_UP;
                }
                if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m617getPageDownEK5gGoQ())) {
                    return KeyCommand.PAGE_DOWN;
                }
                if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m616getMoveHomeEK5gGoQ())) {
                    return KeyCommand.LINE_START;
                }
                if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m615getMoveEndEK5gGoQ())) {
                    return KeyCommand.LINE_END;
                }
                if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m612getEnterEK5gGoQ())) {
                    return KeyCommand.NEW_LINE;
                }
                if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m604getBackspaceEK5gGoQ())) {
                    return KeyCommand.DELETE_PREV_CHAR;
                }
                if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m607getDeleteEK5gGoQ())) {
                    return KeyCommand.DELETE_NEXT_CHAR;
                }
                if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m619getPasteEK5gGoQ())) {
                    return KeyCommand.PASTE;
                }
                if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m606getCutEK5gGoQ())) {
                    return KeyCommand.CUT;
                }
                if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m620getTabEK5gGoQ())) {
                    return KeyCommand.TAB;
                }
                return null;
            }
        };
    }

    public static final KeyMapping getDefaultKeyMapping() {
        return defaultKeyMapping;
    }

    static {
        final KeyMapping commonKeyMapping = commonKeyMapping(new PropertyReference1Impl() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(KeyEvent_androidKt.m2628isCtrlPressedZmokQxo(((KeyEvent) obj).m2613unboximpl()));
            }
        });
        defaultKeyMapping = new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$2$1
            @Override // androidx.compose.foundation.text.KeyMapping
            /* renamed from: map-ZmokQxo */
            public KeyCommand mo590mapZmokQxo(android.view.KeyEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                KeyCommand keyCommand = null;
                if (KeyEvent_androidKt.m2630isShiftPressedZmokQxo(event) && KeyEvent_androidKt.m2628isCtrlPressedZmokQxo(event)) {
                    long m2624getKeyZmokQxo = KeyEvent_androidKt.m2624getKeyZmokQxo(event);
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo, MappedKeys.INSTANCE.m609getDirectionLeftEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_LEFT_WORD;
                    } else if (Key.m2029equalsimpl0(m2624getKeyZmokQxo, MappedKeys.INSTANCE.m610getDirectionRightEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_RIGHT_WORD;
                    } else if (Key.m2029equalsimpl0(m2624getKeyZmokQxo, MappedKeys.INSTANCE.m611getDirectionUpEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_PREV_PARAGRAPH;
                    } else if (Key.m2029equalsimpl0(m2624getKeyZmokQxo, MappedKeys.INSTANCE.m608getDirectionDownEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_NEXT_PARAGRAPH;
                    }
                } else if (KeyEvent_androidKt.m2628isCtrlPressedZmokQxo(event)) {
                    long m2624getKeyZmokQxo2 = KeyEvent_androidKt.m2624getKeyZmokQxo(event);
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m609getDirectionLeftEK5gGoQ())) {
                        keyCommand = KeyCommand.LEFT_WORD;
                    } else if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m610getDirectionRightEK5gGoQ())) {
                        keyCommand = KeyCommand.RIGHT_WORD;
                    } else if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m611getDirectionUpEK5gGoQ())) {
                        keyCommand = KeyCommand.PREV_PARAGRAPH;
                    } else if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m608getDirectionDownEK5gGoQ())) {
                        keyCommand = KeyCommand.NEXT_PARAGRAPH;
                    } else if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m613getHEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_PREV_CHAR;
                    } else if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m607getDeleteEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_NEXT_WORD;
                    } else if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m604getBackspaceEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_PREV_WORD;
                    } else if (Key.m2029equalsimpl0(m2624getKeyZmokQxo2, MappedKeys.INSTANCE.m603getBackslashEK5gGoQ())) {
                        keyCommand = KeyCommand.DESELECT;
                    }
                } else if (KeyEvent_androidKt.m2630isShiftPressedZmokQxo(event)) {
                    long m2624getKeyZmokQxo3 = KeyEvent_androidKt.m2624getKeyZmokQxo(event);
                    if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m616getMoveHomeEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_HOME;
                    } else if (Key.m2029equalsimpl0(m2624getKeyZmokQxo3, MappedKeys.INSTANCE.m615getMoveEndEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_END;
                    }
                }
                return keyCommand == null ? KeyMapping.this.mo590mapZmokQxo(event) : keyCommand;
            }
        };
    }
}
