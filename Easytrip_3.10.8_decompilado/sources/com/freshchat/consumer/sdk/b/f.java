package com.freshchat.consumer.sdk.b;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.freshchat.consumer.sdk.j.af;
import com.freshchat.consumer.sdk.j.ai;

/* loaded from: classes3.dex */
public class f {
    public static ActionBar j(Context context) {
        try {
            if (Class.forName("androidx.appcompat.widget.Toolbar") != null) {
                View findViewById = ((Activity) context).findViewById(R.id.content);
                if (findViewById instanceof FrameLayout) {
                    FrameLayout frameLayout = (FrameLayout) findViewById;
                    View inflate = LayoutInflater.from(context).inflate(com.freshchat.consumer.sdk.R.layout.freshchat_toolbar, (ViewGroup) null);
                    if (inflate != null && (inflate.findViewById(com.freshchat.consumer.sdk.R.id.freshchat_material_toolbar) instanceof Toolbar)) {
                        Toolbar toolbar = (Toolbar) inflate.findViewById(com.freshchat.consumer.sdk.R.id.freshchat_material_toolbar);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 49);
                        layoutParams.setMargins(0, 0, 0, 0);
                        inflate.setLayoutParams(layoutParams);
                        frameLayout.addView(inflate);
                        View childAt = frameLayout.getChildAt(0);
                        if (childAt != null) {
                            int paddingLeft = childAt.getPaddingLeft();
                            int paddingRight = childAt.getPaddingRight();
                            int paddingTop = childAt.getPaddingTop();
                            i.a(context, childAt, paddingLeft, paddingTop + af.h(context, 56), paddingRight, childAt.getPaddingBottom());
                        }
                        if (toolbar != null) {
                            ((AppCompatActivity) context).setSupportActionBar(toolbar);
                        }
                    }
                    ai.e("FRESHCHAT_WARNING", "Toolbar Missing ! Did you uncomment the toolbar widget in layout/freshchat_toolbar.xml and remove the dummy view ?");
                    return null;
                }
            }
            return ((AppCompatActivity) context).getSupportActionBar();
        } catch (ClassNotFoundException e) {
            ai.e("FRESHCHAT_WARNING", "Failed to setup Toolbar based ActionBar", e);
            return null;
        }
    }
}
