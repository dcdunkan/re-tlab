package in.etuwa.app.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import in.etuwa.app.R;
import in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class DialogApplyStudentLeaveBindingImpl extends DialogApplyStudentLeaveBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.loader, 1);
        sparseIntArray.put(R.id.apply_card, 2);
        sparseIntArray.put(R.id.et_reason, 3);
        sparseIntArray.put(R.id.from_date, 4);
        sparseIntArray.put(R.id.to_date, 5);
        sparseIntArray.put(R.id.rg_leave_type, 6);
        sparseIntArray.put(R.id.rb_advance_leave, 7);
        sparseIntArray.put(R.id.rb_normal_leave, 8);
        sparseIntArray.put(R.id.apply_btn, 9);
    }

    public DialogApplyStudentLeaveBindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 10, sIncludes, sViewsWithIds));
    }

    private DialogApplyStudentLeaveBindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (TextView) bindings[9], (LinearLayout) bindings[2], (TextInputEditText) bindings[3], (TextView) bindings[4], (ProgressBar) bindings[1], (RadioButton) bindings[7], (RadioButton) bindings[8], (RadioGroup) bindings[6], (TextView) bindings[5]);
        this.mDirtyFlags = -1L;
        FrameLayout frameLayout = (FrameLayout) bindings[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
        setRootTag(root);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int variableId, Object variable) {
        if (26 != variableId) {
            return false;
        }
        setApplyStudentLeaveViewModel((ApplyStudentLeaveViewModel) variable);
        return true;
    }

    @Override // in.etuwa.app.databinding.DialogApplyStudentLeaveBinding
    public void setApplyStudentLeaveViewModel(ApplyStudentLeaveViewModel ApplyStudentLeaveViewModel) {
        this.mApplyStudentLeaveViewModel = ApplyStudentLeaveViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }
}