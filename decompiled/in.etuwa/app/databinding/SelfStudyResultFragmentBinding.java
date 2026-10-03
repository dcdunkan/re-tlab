package in.etuwa.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import in.etuwa.app.R;
import in.etuwa.app.ui.result.selfstudy.SelfStudyResultViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SelfStudyResultFragmentBinding extends ViewDataBinding {
    public final FloatingActionButton fabSelfStudyResultSemester;

    @Bindable
    protected SelfStudyResultViewModel mSelfStudyResultViewModel;
    public final RecyclerView rvResultSelfStudy;
    public final MaterialCardView selfStudyResultLayout;
    public final TextView semesterText;
    public final Spinner spinnerSem;
    public final SwipeRefreshLayout swipeLayout;

    public abstract void setSelfStudyResultViewModel(SelfStudyResultViewModel selfStudyResultViewModel);

    protected SelfStudyResultFragmentBinding(Object _bindingComponent, View _root, int _localFieldCount, FloatingActionButton fabSelfStudyResultSemester, RecyclerView rvResultSelfStudy, MaterialCardView selfStudyResultLayout, TextView semesterText, Spinner spinnerSem, SwipeRefreshLayout swipeLayout) {
        super(_bindingComponent, _root, _localFieldCount);
        this.fabSelfStudyResultSemester = fabSelfStudyResultSemester;
        this.rvResultSelfStudy = rvResultSelfStudy;
        this.selfStudyResultLayout = selfStudyResultLayout;
        this.semesterText = semesterText;
        this.spinnerSem = spinnerSem;
        this.swipeLayout = swipeLayout;
    }

    public SelfStudyResultViewModel getSelfStudyResultViewModel() {
        return this.mSelfStudyResultViewModel;
    }

    public static SelfStudyResultFragmentBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SelfStudyResultFragmentBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (SelfStudyResultFragmentBinding) ViewDataBinding.inflateInternal(inflater, R.layout.self_study_result_fragment, root, attachToRoot, component);
    }

    public static SelfStudyResultFragmentBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SelfStudyResultFragmentBinding inflate(LayoutInflater inflater, Object component) {
        return (SelfStudyResultFragmentBinding) ViewDataBinding.inflateInternal(inflater, R.layout.self_study_result_fragment, null, false, component);
    }

    public static SelfStudyResultFragmentBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SelfStudyResultFragmentBinding bind(View view, Object component) {
        return (SelfStudyResultFragmentBinding) bind(component, view, R.layout.self_study_result_fragment);
    }
}