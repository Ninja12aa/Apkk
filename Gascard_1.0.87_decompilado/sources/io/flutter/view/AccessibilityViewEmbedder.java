package io.flutter.view;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.accessibility.AccessibilityRecord;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
class AccessibilityViewEmbedder {
    private static final String TAG = "AccessibilityBridge";
    private int nextFlutterId;
    private final View rootAccessibilityView;
    private final p reflectionAccessors = new p();
    private final SparseArray<q> flutterIdToOrigin = new SparseArray<>();
    private final Map<q, Integer> originToFlutterId = new HashMap();
    private final Map<View, Rect> embeddedViewToDisplayBounds = new HashMap();

    public AccessibilityViewEmbedder(View view, int i6) {
        this.rootAccessibilityView = view;
        this.nextFlutterId = i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0095 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void addChildrenToFlutterNode(AccessibilityNodeInfo accessibilityNodeInfo, View view, AccessibilityNodeInfo accessibilityNodeInfo2) {
        Long l4;
        int i6;
        for (int i7 = 0; i7 < accessibilityNodeInfo.getChildCount(); i7++) {
            p pVar = this.reflectionAccessors;
            Method method = pVar.f8460f;
            Field field = pVar.f8459e;
            Method method2 = pVar.f8458d;
            if (method2 != null || (field != null && method != null)) {
                if (method2 != null) {
                    try {
                        l4 = (Long) method2.invoke(accessibilityNodeInfo, Integer.valueOf(i7));
                    } catch (IllegalAccessException e5) {
                        Log.w(TAG, "Failed to access getChildId method.", e5);
                    } catch (InvocationTargetException e6) {
                        Log.w(TAG, "The getChildId method threw an exception when invoked.", e6);
                    }
                } else {
                    try {
                        l4 = (Long) method.invoke(field.get(accessibilityNodeInfo), Integer.valueOf(i7));
                        l4.getClass();
                    } catch (ArrayIndexOutOfBoundsException e7) {
                        e = e7;
                        Log.w(TAG, "The longArrayGetIndex method threw an exception when invoked.", e);
                        l4 = null;
                        if (l4 == null) {
                        }
                    } catch (IllegalAccessException e8) {
                        Log.w(TAG, "Failed to access longArrayGetIndex method or the childNodeId field.", e8);
                    } catch (InvocationTargetException e9) {
                        e = e9;
                        Log.w(TAG, "The longArrayGetIndex method threw an exception when invoked.", e);
                        l4 = null;
                        if (l4 == null) {
                        }
                    }
                }
                if (l4 == null) {
                    int longValue = (int) (l4.longValue() >> 32);
                    q qVar = new q(view, longValue);
                    if (this.originToFlutterId.containsKey(qVar)) {
                        i6 = this.originToFlutterId.get(qVar).intValue();
                    } else {
                        int i8 = this.nextFlutterId;
                        this.nextFlutterId = i8 + 1;
                        cacheVirtualIdMappings(view, longValue, i8);
                        i6 = i8;
                    }
                    accessibilityNodeInfo2.addChild(this.rootAccessibilityView, i6);
                }
            }
            l4 = null;
            if (l4 == null) {
            }
        }
    }

    private void cacheVirtualIdMappings(View view, int i6, int i7) {
        q qVar = new q(view, i6);
        this.originToFlutterId.put(qVar, Integer.valueOf(i7));
        this.flutterIdToOrigin.put(i7, qVar);
    }

    private AccessibilityNodeInfo convertToFlutterNode(AccessibilityNodeInfo accessibilityNodeInfo, int i6, View view) {
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(this.rootAccessibilityView, i6);
        obtain.setPackageName(this.rootAccessibilityView.getContext().getPackageName());
        obtain.setSource(this.rootAccessibilityView, i6);
        obtain.setClassName(accessibilityNodeInfo.getClassName());
        Rect rect = this.embeddedViewToDisplayBounds.get(view);
        copyAccessibilityFields(accessibilityNodeInfo, obtain);
        setFlutterNodesTranslateBounds(accessibilityNodeInfo, rect, obtain);
        addChildrenToFlutterNode(accessibilityNodeInfo, view, obtain);
        setFlutterNodeParent(accessibilityNodeInfo, view, obtain);
        return obtain;
    }

    private void copyAccessibilityFields(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2) {
        accessibilityNodeInfo2.setAccessibilityFocused(accessibilityNodeInfo.isAccessibilityFocused());
        accessibilityNodeInfo2.setCheckable(accessibilityNodeInfo.isCheckable());
        accessibilityNodeInfo2.setChecked(accessibilityNodeInfo.isChecked());
        accessibilityNodeInfo2.setContentDescription(accessibilityNodeInfo.getContentDescription());
        accessibilityNodeInfo2.setEnabled(accessibilityNodeInfo.isEnabled());
        accessibilityNodeInfo2.setClickable(accessibilityNodeInfo.isClickable());
        accessibilityNodeInfo2.setFocusable(accessibilityNodeInfo.isFocusable());
        accessibilityNodeInfo2.setFocused(accessibilityNodeInfo.isFocused());
        accessibilityNodeInfo2.setLongClickable(accessibilityNodeInfo.isLongClickable());
        accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo.getMovementGranularities());
        accessibilityNodeInfo2.setPassword(accessibilityNodeInfo.isPassword());
        accessibilityNodeInfo2.setScrollable(accessibilityNodeInfo.isScrollable());
        accessibilityNodeInfo2.setSelected(accessibilityNodeInfo.isSelected());
        accessibilityNodeInfo2.setText(accessibilityNodeInfo.getText());
        accessibilityNodeInfo2.setVisibleToUser(accessibilityNodeInfo.isVisibleToUser());
        accessibilityNodeInfo2.setEditable(accessibilityNodeInfo.isEditable());
        accessibilityNodeInfo2.setCanOpenPopup(accessibilityNodeInfo.canOpenPopup());
        accessibilityNodeInfo2.setCollectionInfo(accessibilityNodeInfo.getCollectionInfo());
        accessibilityNodeInfo2.setCollectionItemInfo(accessibilityNodeInfo.getCollectionItemInfo());
        accessibilityNodeInfo2.setContentInvalid(accessibilityNodeInfo.isContentInvalid());
        accessibilityNodeInfo2.setDismissable(accessibilityNodeInfo.isDismissable());
        accessibilityNodeInfo2.setInputType(accessibilityNodeInfo.getInputType());
        accessibilityNodeInfo2.setLiveRegion(accessibilityNodeInfo.getLiveRegion());
        accessibilityNodeInfo2.setMultiLine(accessibilityNodeInfo.isMultiLine());
        accessibilityNodeInfo2.setRangeInfo(accessibilityNodeInfo.getRangeInfo());
        accessibilityNodeInfo2.setError(accessibilityNodeInfo.getError());
        accessibilityNodeInfo2.setMaxTextLength(accessibilityNodeInfo.getMaxTextLength());
        accessibilityNodeInfo2.setContextClickable(accessibilityNodeInfo.isContextClickable());
        accessibilityNodeInfo2.setDrawingOrder(accessibilityNodeInfo.getDrawingOrder());
        accessibilityNodeInfo2.setImportantForAccessibility(accessibilityNodeInfo.isImportantForAccessibility());
        if (Build.VERSION.SDK_INT >= 26) {
            accessibilityNodeInfo2.setAvailableExtraData(accessibilityNodeInfo.getAvailableExtraData());
            accessibilityNodeInfo2.setHintText(accessibilityNodeInfo.getHintText());
            accessibilityNodeInfo2.setShowingHintText(accessibilityNodeInfo.isShowingHintText());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void setFlutterNodeParent(AccessibilityNodeInfo accessibilityNodeInfo, View view, AccessibilityNodeInfo accessibilityNodeInfo2) {
        Long l4;
        Method method = this.reflectionAccessors.f8456b;
        Long l6 = null;
        if (method != null) {
            try {
                l4 = (Long) method.invoke(accessibilityNodeInfo, null);
                l4.getClass();
            } catch (IllegalAccessException e5) {
                Log.w(TAG, "Failed to access getParentNodeId method.", e5);
            } catch (InvocationTargetException e6) {
                Log.w(TAG, "The getParentNodeId method threw an exception when invoked.", e6);
            }
            if (l4 == null) {
                Integer num = this.originToFlutterId.get(new q(view, (int) (l4.longValue() >> 32)));
                if (num != null) {
                    accessibilityNodeInfo2.setParent(this.rootAccessibilityView, num.intValue());
                    return;
                }
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Log.w(TAG, "Unexpected Android version. Unable to find the parent ID.");
        } else {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
            Parcel obtain2 = Parcel.obtain();
            obtain2.setDataPosition(0);
            obtain.writeToParcel(obtain2, 0);
            obtain2.setDataPosition(0);
            long readLong = obtain2.readLong();
            if (p.b(readLong, 0)) {
                obtain2.readInt();
            }
            if (p.b(readLong, 1)) {
                obtain2.readLong();
            }
            if (p.b(readLong, 2)) {
                obtain2.readInt();
            }
            if (p.b(readLong, 3)) {
                l6 = Long.valueOf(obtain2.readLong());
            }
            obtain2.recycle();
        }
        l4 = l6;
        if (l4 == null) {
        }
    }

    private void setFlutterNodesTranslateBounds(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect, AccessibilityNodeInfo accessibilityNodeInfo2) {
        Rect rect2 = new Rect();
        accessibilityNodeInfo.getBoundsInParent(rect2);
        accessibilityNodeInfo2.setBoundsInParent(rect2);
        Rect rect3 = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect3);
        rect3.offset(rect.left, rect.top);
        accessibilityNodeInfo2.setBoundsInScreen(rect3);
    }

    public AccessibilityNodeInfo createAccessibilityNodeInfo(int i6) {
        AccessibilityNodeInfo createAccessibilityNodeInfo;
        q qVar = this.flutterIdToOrigin.get(i6);
        if (qVar == null) {
            return null;
        }
        View view = qVar.f8461a;
        if (!this.embeddedViewToDisplayBounds.containsKey(view) || view.getAccessibilityNodeProvider() == null || (createAccessibilityNodeInfo = view.getAccessibilityNodeProvider().createAccessibilityNodeInfo(qVar.f8462b)) == null) {
            return null;
        }
        return convertToFlutterNode(createAccessibilityNodeInfo, i6, view);
    }

    public Integer getRecordFlutterId(View view, AccessibilityRecord accessibilityRecord) {
        Long a6 = p.a(this.reflectionAccessors, accessibilityRecord);
        if (a6 == null) {
            return null;
        }
        return this.originToFlutterId.get(new q(view, (int) (a6.longValue() >> 32)));
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0027 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AccessibilityNodeInfo getRootNode(View view, int i6, Rect rect) {
        Long l4;
        AccessibilityNodeInfo createAccessibilityNodeInfo = view.createAccessibilityNodeInfo();
        Method method = this.reflectionAccessors.f8455a;
        if (method != null) {
            try {
                l4 = (Long) method.invoke(createAccessibilityNodeInfo, null);
            } catch (IllegalAccessException e5) {
                Log.w(TAG, "Failed to access getSourceNodeId method.", e5);
            } catch (InvocationTargetException e6) {
                Log.w(TAG, "The getSourceNodeId method threw an exception when invoked.", e6);
            }
            if (l4 != null) {
                return null;
            }
            this.embeddedViewToDisplayBounds.put(view, rect);
            cacheVirtualIdMappings(view, (int) (l4.longValue() >> 32), i6);
            return convertToFlutterNode(createAccessibilityNodeInfo, i6, view);
        }
        l4 = null;
        if (l4 != null) {
        }
    }

    public boolean onAccessibilityHoverEvent(int i6, MotionEvent motionEvent) {
        q qVar = this.flutterIdToOrigin.get(i6);
        if (qVar == null) {
            return false;
        }
        View view = qVar.f8461a;
        Rect rect = this.embeddedViewToDisplayBounds.get(view);
        int pointerCount = motionEvent.getPointerCount();
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i7 = 0; i7 < motionEvent.getPointerCount(); i7++) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerPropertiesArr[i7] = pointerProperties;
            motionEvent.getPointerProperties(i7, pointerProperties);
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            motionEvent.getPointerCoords(i7, pointerCoords);
            MotionEvent.PointerCoords pointerCoords2 = new MotionEvent.PointerCoords(pointerCoords);
            pointerCoordsArr[i7] = pointerCoords2;
            pointerCoords2.x -= rect.left;
            pointerCoords2.y -= rect.top;
        }
        return view.dispatchGenericMotionEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getPointerCount(), pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags()));
    }

    public boolean performAction(int i6, int i7, Bundle bundle) {
        AccessibilityNodeProvider accessibilityNodeProvider;
        q qVar = this.flutterIdToOrigin.get(i6);
        if (qVar == null || (accessibilityNodeProvider = qVar.f8461a.getAccessibilityNodeProvider()) == null) {
            return false;
        }
        return accessibilityNodeProvider.performAction(qVar.f8462b, i7, bundle);
    }

    public View platformViewOfNode(int i6) {
        q qVar = this.flutterIdToOrigin.get(i6);
        if (qVar == null) {
            return null;
        }
        return qVar.f8461a;
    }

    public boolean requestSendAccessibilityEvent(View view, View view2, AccessibilityEvent accessibilityEvent) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(accessibilityEvent);
        Long a6 = p.a(this.reflectionAccessors, accessibilityEvent);
        if (a6 != null) {
            int longValue = (int) (a6.longValue() >> 32);
            Integer num = this.originToFlutterId.get(new q(view, longValue));
            if (num == null) {
                int i6 = this.nextFlutterId;
                this.nextFlutterId = i6 + 1;
                Integer valueOf = Integer.valueOf(i6);
                cacheVirtualIdMappings(view, longValue, i6);
                num = valueOf;
            }
            obtain.setSource(this.rootAccessibilityView, num.intValue());
            obtain.setClassName(accessibilityEvent.getClassName());
            obtain.setPackageName(accessibilityEvent.getPackageName());
            for (int i7 = 0; i7 < obtain.getRecordCount(); i7++) {
                AccessibilityRecord record = obtain.getRecord(i7);
                Long a7 = p.a(this.reflectionAccessors, record);
                if (a7 != null) {
                    q qVar = new q(view, (int) (a7.longValue() >> 32));
                    if (this.originToFlutterId.containsKey(qVar)) {
                        record.setSource(this.rootAccessibilityView, this.originToFlutterId.get(qVar).intValue());
                    }
                }
            }
            return this.rootAccessibilityView.getParent().requestSendAccessibilityEvent(view2, obtain);
        }
        return false;
    }
}
