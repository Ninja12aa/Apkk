package q;

import U.C0279d;
import U.InterfaceC0278c;
import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* renamed from: q.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1097D {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        InterfaceC0278c interfaceC0278c;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                interfaceC0278c = new D0.n(clipData, 3);
            } else {
                C0279d c0279d = new C0279d();
                c0279d.f6668b = clipData;
                c0279d.f6669c = 3;
                interfaceC0278c = c0279d;
            }
            U.L.i(textView, interfaceC0278c.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        InterfaceC0278c interfaceC0278c;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            interfaceC0278c = new D0.n(clipData, 3);
        } else {
            C0279d c0279d = new C0279d();
            c0279d.f6668b = clipData;
            c0279d.f6669c = 3;
            interfaceC0278c = c0279d;
        }
        U.L.i(view, interfaceC0278c.build());
        return true;
    }
}
