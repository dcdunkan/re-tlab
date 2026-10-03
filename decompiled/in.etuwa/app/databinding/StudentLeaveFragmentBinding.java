package in.etuwa.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import in.etuwa.app.R;
import in.etuwa.app.ui.leave.student.StudentLeaveViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class StudentLeaveFragmentBinding extends ViewDataBinding {
    public final FloatingActionButton fabAddLeave;

    @Bindable
    protected StudentLeaveViewModel mStudentLeaveViewModel;
    public final RecyclerView rvStudentLeave;
    public final SwipeRefreshLayout swipeLayout;

    public abstract void setStudentLeaveViewModel(StudentLeaveViewModel studentLeaveViewModel);

    protected StudentLeaveFragmentBinding(Object _bindingComponent, View _root, int _localFieldCount, FloatingActionButton fabAddLeave, RecyclerView rvStudentLeave, SwipeRefreshLayout swipeLayout) {
        super(_bindingComponent, _root, _localFieldCount);
        this.fabAddLeave = fabAddLeave;
        this.rvStudentLeave = rvStudentLeave;
        this.swipeLayout = swipeLayout;
    }

    public StudentLeaveViewModel getStudentLeaveViewModel() {
        return this.mStudentLeaveViewModel;
    }

    public static StudentLeaveFragmentBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static StudentLeaveFragmentBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (StudentLeaveFragmentBinding) ViewDataBinding.inflateInternal(inflater, R.layout.student_leave_fragment, root, attachToRoot, component);
    }

    public static StudentLeaveFragmentBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static StudentLeaveFragmentBinding inflate(LayoutInflater inflater, Object component) {
        return (StudentLeaveFragmentBinding) ViewDataBinding.inflateInternal(inflater, R.layout.student_leave_fragment, null, false, component);
    }

    public static StudentLeaveFragmentBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static StudentLeaveFragmentBinding bind(View view, Object component) {
        return (StudentLeaveFragmentBinding) bind(component, view, R.layout.student_leave_fragment);
    }
}