package in.etuwa.app.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import in.etuwa.app.R;
import in.etuwa.app.ui.examregistration.examsubjects.detaildialog.ExamSubjectDetailViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class DialogExamSubjectDetailsBindingImpl extends DialogExamSubjectDetailsBinding {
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
        sparseIntArray.put(R.id.due_layout, 1);
        sparseIntArray.put(R.id.tv_amount, 2);
        sparseIntArray.put(R.id.ll_fixed_heads, 3);
        sparseIntArray.put(R.id.tv_fixed, 4);
        sparseIntArray.put(R.id.tv_fine, 5);
        sparseIntArray.put(R.id.tv_total, 6);
        sparseIntArray.put(R.id.pay_now_btn, 7);
    }

    public DialogExamSubjectDetailsBindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 8, sIncludes, sViewsWithIds));
    }

    private DialogExamSubjectDetailsBindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (LinearLayout) bindings[1], (LinearLayout) bindings[3], (TextView) bindings[7], (TextView) bindings[2], (TextView) bindings[5], (TextView) bindings[4], (TextView) bindings[6]);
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
        if (83 != variableId) {
            return false;
        }
        setExamSubjectDetailViewModel((ExamSubjectDetailViewModel) variable);
        return true;
    }

    @Override // in.etuwa.app.databinding.DialogExamSubjectDetailsBinding
    public void setExamSubjectDetailViewModel(ExamSubjectDetailViewModel ExamSubjectDetailViewModel) {
        this.mExamSubjectDetailViewModel = ExamSubjectDetailViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }
}