package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public final class BottomSheetBinding implements ViewBinding {
    public final ConstraintLayout bottomSheet;
    public final ConstraintLayout clContainerAllInformation;
    public final ConstraintLayout clContainerDataCalculateRoute;
    public final ConstraintLayout clContainerListCasetas;
    public final ConstraintLayout clContainerListIndicaciones;
    public final ConstraintLayout clContainerOneData;
    public final ConstraintLayout clContainerThreeData;
    public final ConstraintLayout clContainerTotalCostCasetas;
    public final ConstraintLayout clContainerTotalDistance;
    public final ConstraintLayout clContainerTripTime;
    public final ConstraintLayout clContainerTwoData;
    public final Guideline glOneDataCalculateRoute;
    public final Guideline glTwoDataCalculateRoute;
    public final ImageView ivTotalCostCasetas;
    public final ImageView ivTotalDistance;
    public final ImageView ivTripTime;
    public final ProgressBar loader;
    public final NestedScrollView nestedScroll;
    private final ConstraintLayout rootView;
    public final RecyclerView rvCasetas;
    public final RecyclerView rvIndicaciones;
    public final TextView tvCurrentTrafic;
    public final TextView tvTitleCruceCasetas;
    public final TextView tvTitleIndicaciones;
    public final TextView tvTitleInfoMyRoute;
    public final TextView tvTitleTotalCostCasetas;
    public final TextView tvTitleTotalDistance;
    public final TextView tvTitleTripTime;
    public final TextView tvTotalCostCasetas;
    public final TextView tvTotalDistance;
    public final TextView tvTripTime;
    public final View viewOneDataCalculateRoute;
    public final View viewTop;
    public final View viewTwoDataCalculateRoute;

    private BottomSheetBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, ConstraintLayout constraintLayout8, ConstraintLayout constraintLayout9, ConstraintLayout constraintLayout10, ConstraintLayout constraintLayout11, ConstraintLayout constraintLayout12, Guideline guideline, Guideline guideline2, ImageView imageView, ImageView imageView2, ImageView imageView3, ProgressBar progressBar, NestedScrollView nestedScrollView, RecyclerView recyclerView, RecyclerView recyclerView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, View view, View view2, View view3) {
        this.rootView = constraintLayout;
        this.bottomSheet = constraintLayout2;
        this.clContainerAllInformation = constraintLayout3;
        this.clContainerDataCalculateRoute = constraintLayout4;
        this.clContainerListCasetas = constraintLayout5;
        this.clContainerListIndicaciones = constraintLayout6;
        this.clContainerOneData = constraintLayout7;
        this.clContainerThreeData = constraintLayout8;
        this.clContainerTotalCostCasetas = constraintLayout9;
        this.clContainerTotalDistance = constraintLayout10;
        this.clContainerTripTime = constraintLayout11;
        this.clContainerTwoData = constraintLayout12;
        this.glOneDataCalculateRoute = guideline;
        this.glTwoDataCalculateRoute = guideline2;
        this.ivTotalCostCasetas = imageView;
        this.ivTotalDistance = imageView2;
        this.ivTripTime = imageView3;
        this.loader = progressBar;
        this.nestedScroll = nestedScrollView;
        this.rvCasetas = recyclerView;
        this.rvIndicaciones = recyclerView2;
        this.tvCurrentTrafic = textView;
        this.tvTitleCruceCasetas = textView2;
        this.tvTitleIndicaciones = textView3;
        this.tvTitleInfoMyRoute = textView4;
        this.tvTitleTotalCostCasetas = textView5;
        this.tvTitleTotalDistance = textView6;
        this.tvTitleTripTime = textView7;
        this.tvTotalCostCasetas = textView8;
        this.tvTotalDistance = textView9;
        this.tvTripTime = textView10;
        this.viewOneDataCalculateRoute = view;
        this.viewTop = view2;
        this.viewTwoDataCalculateRoute = view3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static BottomSheetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static BottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.bottom_sheet, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static BottomSheetBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.clContainerAllInformation;
        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clContainerAllInformation);
        if (constraintLayout2 != null) {
            i = R.id.clContainerDataCalculateRoute;
            ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clContainerDataCalculateRoute);
            if (constraintLayout3 != null) {
                i = R.id.clContainerListCasetas;
                ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clContainerListCasetas);
                if (constraintLayout4 != null) {
                    i = R.id.clContainerListIndicaciones;
                    ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clContainerListIndicaciones);
                    if (constraintLayout5 != null) {
                        i = R.id.clContainerOneData;
                        ConstraintLayout constraintLayout6 = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clContainerOneData);
                        if (constraintLayout6 != null) {
                            i = R.id.clContainerThreeData;
                            ConstraintLayout constraintLayout7 = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clContainerThreeData);
                            if (constraintLayout7 != null) {
                                i = R.id.clContainerTotalCostCasetas;
                                ConstraintLayout constraintLayout8 = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clContainerTotalCostCasetas);
                                if (constraintLayout8 != null) {
                                    i = R.id.clContainerTotalDistance;
                                    ConstraintLayout constraintLayout9 = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clContainerTotalDistance);
                                    if (constraintLayout9 != null) {
                                        i = R.id.clContainerTripTime;
                                        ConstraintLayout constraintLayout10 = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clContainerTripTime);
                                        if (constraintLayout10 != null) {
                                            i = R.id.clContainerTwoData;
                                            ConstraintLayout constraintLayout11 = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clContainerTwoData);
                                            if (constraintLayout11 != null) {
                                                i = R.id.glOneDataCalculateRoute;
                                                Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, R.id.glOneDataCalculateRoute);
                                                if (guideline != null) {
                                                    i = R.id.glTwoDataCalculateRoute;
                                                    Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, R.id.glTwoDataCalculateRoute);
                                                    if (guideline2 != null) {
                                                        i = R.id.ivTotalCostCasetas;
                                                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.ivTotalCostCasetas);
                                                        if (imageView != null) {
                                                            i = R.id.ivTotalDistance;
                                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.ivTotalDistance);
                                                            if (imageView2 != null) {
                                                                i = R.id.ivTripTime;
                                                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R.id.ivTripTime);
                                                                if (imageView3 != null) {
                                                                    i = R.id.loader;
                                                                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, R.id.loader);
                                                                    if (progressBar != null) {
                                                                        i = R.id.nested_scroll;
                                                                        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, R.id.nested_scroll);
                                                                        if (nestedScrollView != null) {
                                                                            i = R.id.rvCasetas;
                                                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.rvCasetas);
                                                                            if (recyclerView != null) {
                                                                                i = R.id.rvIndicaciones;
                                                                                RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, R.id.rvIndicaciones);
                                                                                if (recyclerView2 != null) {
                                                                                    i = R.id.tvCurrentTrafic;
                                                                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tvCurrentTrafic);
                                                                                    if (textView != null) {
                                                                                        i = R.id.tvTitleCruceCasetas;
                                                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.tvTitleCruceCasetas);
                                                                                        if (textView2 != null) {
                                                                                            i = R.id.tvTitleIndicaciones;
                                                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.tvTitleIndicaciones);
                                                                                            if (textView3 != null) {
                                                                                                i = R.id.tvTitleInfoMyRoute;
                                                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.tvTitleInfoMyRoute);
                                                                                                if (textView4 != null) {
                                                                                                    i = R.id.tvTitleTotalCostCasetas;
                                                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R.id.tvTitleTotalCostCasetas);
                                                                                                    if (textView5 != null) {
                                                                                                        i = R.id.tvTitleTotalDistance;
                                                                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R.id.tvTitleTotalDistance);
                                                                                                        if (textView6 != null) {
                                                                                                            i = R.id.tvTitleTripTime;
                                                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R.id.tvTitleTripTime);
                                                                                                            if (textView7 != null) {
                                                                                                                i = R.id.tvTotalCostCasetas;
                                                                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(view, R.id.tvTotalCostCasetas);
                                                                                                                if (textView8 != null) {
                                                                                                                    i = R.id.tvTotalDistance;
                                                                                                                    TextView textView9 = (TextView) ViewBindings.findChildViewById(view, R.id.tvTotalDistance);
                                                                                                                    if (textView9 != null) {
                                                                                                                        i = R.id.tvTripTime;
                                                                                                                        TextView textView10 = (TextView) ViewBindings.findChildViewById(view, R.id.tvTripTime);
                                                                                                                        if (textView10 != null) {
                                                                                                                            i = R.id.viewOneDataCalculateRoute;
                                                                                                                            View findChildViewById = ViewBindings.findChildViewById(view, R.id.viewOneDataCalculateRoute);
                                                                                                                            if (findChildViewById != null) {
                                                                                                                                i = R.id.viewTop;
                                                                                                                                View findChildViewById2 = ViewBindings.findChildViewById(view, R.id.viewTop);
                                                                                                                                if (findChildViewById2 != null) {
                                                                                                                                    i = R.id.viewTwoDataCalculateRoute;
                                                                                                                                    View findChildViewById3 = ViewBindings.findChildViewById(view, R.id.viewTwoDataCalculateRoute);
                                                                                                                                    if (findChildViewById3 != null) {
                                                                                                                                        return new BottomSheetBinding(constraintLayout, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, constraintLayout6, constraintLayout7, constraintLayout8, constraintLayout9, constraintLayout10, constraintLayout11, guideline, guideline2, imageView, imageView2, imageView3, progressBar, nestedScrollView, recyclerView, recyclerView2, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, findChildViewById, findChildViewById2, findChildViewById3);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
