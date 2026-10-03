package in.etuwa.app.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import in.etuwa.app.R;
import in.etuwa.app.ui.survey.teachersurvey.teachersurveyquestions.TeacherSurveyQuestionViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentTeacherSurveyQuestionsBindingImpl extends FragmentTeacherSurveyQuestionsBinding {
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
        sparseIntArray.put(R.id.mbits_lyt, 7);
        sparseIntArray.put(R.id.teacher_img, 8);
        sparseIntArray.put(R.id.sem_tv, 9);
        sparseIntArray.put(R.id.sub_label_tv, 10);
        sparseIntArray.put(R.id.teacher_survey_question_no, 11);
        sparseIntArray.put(R.id.required_tv, 12);
        sparseIntArray.put(R.id.teacher_survey_question, 13);
        sparseIntArray.put(R.id.multiple_answer_lyt, 14);
        sparseIntArray.put(R.id.teacher_survey_questions_multiple, 15);
        sparseIntArray.put(R.id.option_1, 16);
        sparseIntArray.put(R.id.option_2, 17);
        sparseIntArray.put(R.id.option_3, 18);
        sparseIntArray.put(R.id.option_4, 19);
        sparseIntArray.put(R.id.option_5, 20);
        sparseIntArray.put(R.id.option_6, 21);
        sparseIntArray.put(R.id.option_7, 22);
        sparseIntArray.put(R.id.option_8, 23);
        sparseIntArray.put(R.id.descriptive_answer_lyt, 24);
        sparseIntArray.put(R.id.mt_descriptive, 25);
        sparseIntArray.put(R.id.et_descriptive, 26);
        sparseIntArray.put(R.id.final_questions_lyt, 27);
        sparseIntArray.put(R.id.mt_strength, 28);
        sparseIntArray.put(R.id.et_strength, 29);
        sparseIntArray.put(R.id.mt_remarks, 30);
        sparseIntArray.put(R.id.et_remarks, 31);
        sparseIntArray.put(R.id.back_btn, 32);
        sparseIntArray.put(R.id.next_btn, 33);
        sparseIntArray.put(R.id.finish_btn, 34);
    }

    public FragmentTeacherSurveyQuestionsBindingImpl(DataBindingComponent bindingComponent, View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 35, sIncludes, sViewsWithIds));
    }

    private FragmentTeacherSurveyQuestionsBindingImpl(DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0, (MaterialButton) bindings[32], (LinearLayout) bindings[24], (TextInputEditText) bindings[26], (TextInputEditText) bindings[31], (TextInputEditText) bindings[29], (LinearLayout) bindings[27], (MaterialButton) bindings[34], (CardView) bindings[7], (TextInputLayout) bindings[25], (TextInputLayout) bindings[30], (TextInputLayout) bindings[28], (LinearLayout) bindings[14], (MaterialButton) bindings[33], (RadioButton) bindings[16], (RadioButton) bindings[17], (RadioButton) bindings[18], (RadioButton) bindings[19], (RadioButton) bindings[20], (RadioButton) bindings[21], (RadioButton) bindings[22], (RadioButton) bindings[23], (TextView) bindings[4], (TextView) bindings[12], (RecyclerView) bindings[6], (TextView) bindings[9], (TextView) bindings[10], (TextView) bindings[3], (ProgressBar) bindings[5], (TextView) bindings[2], (ImageView) bindings[8], (TextView) bindings[13], (TextView) bindings[11], (RadioGroup) bindings[15]);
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
        if (2 != variableId) {
            return false;
        }
        setTeacherSurveyQuestionViewModel((TeacherSurveyQuestionViewModel) variable);
        return true;
    }

    @Override // in.etuwa.app.databinding.FragmentTeacherSurveyQuestionsBinding
    public void setTeacherSurveyQuestionViewModel(TeacherSurveyQuestionViewModel TeacherSurveyQuestionViewModel) {
        this.mTeacherSurveyQuestionViewModel = TeacherSurveyQuestionViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }
}