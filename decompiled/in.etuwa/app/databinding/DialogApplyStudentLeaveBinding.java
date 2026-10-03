package in.etuwa.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import in.etuwa.app.R;
import in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DialogApplyStudentLeaveBinding extends ViewDataBinding {
    public final TextView applyBtn;
    public final LinearLayout applyCard;
    public final TextInputEditText etReason;
    public final TextView fromDate;
    public final ProgressBar loader;

    @Bindable
    protected ApplyStudentLeaveViewModel mApplyStudentLeaveViewModel;
    public final RadioButton rbAdvanceLeave;
    public final RadioButton rbNormalLeave;
    public final RadioGroup rgLeaveType;
    public final TextView toDate;

    public abstract void setApplyStudentLeaveViewModel(ApplyStudentLeaveViewModel applyStudentLeaveViewModel);

    protected DialogApplyStudentLeaveBinding(Object _bindingComponent, View _root, int _localFieldCount, TextView applyBtn, LinearLayout applyCard, TextInputEditText etReason, TextView fromDate, ProgressBar loader, RadioButton rbAdvanceLeave, RadioButton rbNormalLeave, RadioGroup rgLeaveType, TextView toDate) {
        super(_bindingComponent, _root, _localFieldCount);
        this.applyBtn = applyBtn;
        this.applyCard = applyCard;
        this.etReason = etReason;
        this.fromDate = fromDate;
        this.loader = loader;
        this.rbAdvanceLeave = rbAdvanceLeave;
        this.rbNormalLeave = rbNormalLeave;
        this.rgLeaveType = rgLeaveType;
        this.toDate = toDate;
    }

    public ApplyStudentLeaveViewModel getApplyStudentLeaveViewModel() {
        return this.mApplyStudentLeaveViewModel;
    }

    public static DialogApplyStudentLeaveBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DialogApplyStudentLeaveBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (DialogApplyStudentLeaveBinding) ViewDataBinding.inflateInternal(inflater, R.layout.dialog_apply_student_leave, root, attachToRoot, component);
    }

    public static DialogApplyStudentLeaveBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DialogApplyStudentLeaveBinding inflate(LayoutInflater inflater, Object component) {
        return (DialogApplyStudentLeaveBinding) ViewDataBinding.inflateInternal(inflater, R.layout.dialog_apply_student_leave, null, false, component);
    }

    public static DialogApplyStudentLeaveBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DialogApplyStudentLeaveBinding bind(View view, Object component) {
        return (DialogApplyStudentLeaveBinding) bind(component, view, R.layout.dialog_apply_student_leave);
    }
}