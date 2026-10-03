package in.etuwa.app.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import in.etuwa.app.R;
import in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentPlacementSurveyQuestionsBindingImpl extends FragmentPlacementSurveyQuestionsBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ViewProgressBarBinding mboundView0;
    private final CoordinatorLayout mboundView01;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.surveyText, 2);
        sparseIntArray.put(R.id.sub_tv, 3);
        sparseIntArray.put(R.id.question_tv, 4);
        sparseIntArray.put(R.id.survey_progress, 5);
        sparseIntArray.put(R.id.rv_question_no, 6);
        sparseIntArray.put(R.id.placement_survey_question_no, 7);
        sparseIntArray.put(R.id.placement_survey_question, 8);
        sparseIntArray.put(R.id.multiple_answer_lyt, 9);
        sparseIntArray.put(R.id.rg_options, 10);
        sparseIntArray.put(R.id.descriptive_answer_lyt, 11);
        sparseIntArray.put(R.id.mt_descriptive, 12);
        sparseIntArray.put(R.id.et_descriptive, 13);
        sparseIntArray.put(R.id.back_btn, 14);
        sparseIntArray.put(R.id.btn_spacer, 15);
        sparseIntArray.put(R.id.next_btn, 16);
        sparseIntArray.put(R.id.finish_btn, 17);
    }

    public FragmentPlacementSurveyQuestionsBindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 18, sIncludes, sViewsWithIds));
    }

    private FragmentPlacementSurveyQuestionsBindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (MaterialButton) bindings[14], (View) bindings[15], (LinearLayout) bindings[11], (TextInputEditText) bindings[13], (MaterialButton) bindings[17], (TextInputLayout) bindings[12], (LinearLayout) bindings[9], (MaterialButton) bindings[16], (TextView) bindings[8], (TextView) bindings[7], (TextView) bindings[4], (RadioGroup) bindings[10], (RecyclerView) bindings[6], (TextView) bindings[3], (ProgressBar) bindings[5], (TextView) bindings[2]);
        this.mDirtyFlags = -1L;
        Object obj = bindings[1];
        this.mboundView0 = obj != null ? ViewProgressBarBinding.bind((View) obj) : null;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) bindings[0];
        this.mboundView01 = coordinatorLayout;
        coordinatorLayout.setTag(null);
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
        if (165 != variableId) {
            return false;
        }
        setPlacementSurveyQuestionsViewModel((PlacementSurveyQuestionsViewModel) variable);
        return true;
    }

    @Override // in.etuwa.app.databinding.FragmentPlacementSurveyQuestionsBinding
    public void setPlacementSurveyQuestionsViewModel(PlacementSurveyQuestionsViewModel PlacementSurveyQuestionsViewModel) {
        this.mPlacementSurveyQuestionsViewModel = PlacementSurveyQuestionsViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }
}