package com.google.android.material.slider;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class BaseSlider$SliderState extends View.BaseSavedState {
    public static final Parcelable.Creator<BaseSlider$SliderState> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    float f9946b;

    /* renamed from: e, reason: collision with root package name */
    float f9947e;

    /* renamed from: f, reason: collision with root package name */
    ArrayList f9948f;

    /* renamed from: g, reason: collision with root package name */
    float f9949g;

    /* renamed from: h, reason: collision with root package name */
    boolean f9950h;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaseSlider$SliderState createFromParcel(Parcel parcel) {
            return new BaseSlider$SliderState(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BaseSlider$SliderState[] newArray(int i6) {
            return new BaseSlider$SliderState[i6];
        }
    }

    /* synthetic */ BaseSlider$SliderState(Parcel parcel, com.google.android.material.slider.a aVar) {
        this(parcel);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeFloat(this.f9946b);
        parcel.writeFloat(this.f9947e);
        parcel.writeList(this.f9948f);
        parcel.writeFloat(this.f9949g);
        parcel.writeBooleanArray(new boolean[]{this.f9950h});
    }

    private BaseSlider$SliderState(Parcel parcel) {
        super(parcel);
        this.f9946b = parcel.readFloat();
        this.f9947e = parcel.readFloat();
        ArrayList arrayList = new ArrayList();
        this.f9948f = arrayList;
        parcel.readList(arrayList, Float.class.getClassLoader());
        this.f9949g = parcel.readFloat();
        this.f9950h = parcel.createBooleanArray()[0];
    }
}
