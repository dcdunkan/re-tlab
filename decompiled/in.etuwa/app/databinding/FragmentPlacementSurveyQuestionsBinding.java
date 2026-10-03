package in.etuwa.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import in.etuwa.app.R;
import in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentPlacementSurveyQuestionsBinding extends ViewDataBinding {
    public final MaterialButton backBtn;
    public final View btnSpacer;
    public final LinearLayout descriptiveAnswerLyt;
    public final TextInputEditText etDescriptive;
    public final MaterialButton finishBtn;

    @Bindable
    protected PlacementSurveyQuestionsViewModel mPlacementSurveyQuestionsViewModel;
    public final TextInputLayout mtDescriptive;
    public final LinearLayout multipleAnswerLyt;
    public final MaterialButton nextBtn;
    public final TextView placementSurveyQuestion;
    public final TextView placementSurveyQuestionNo;
    public final TextView questionTv;
    public final RadioGroup rgOptions;
    public final RecyclerView rvQuestionNo;
    public final TextView subTv;
    public final ProgressBar surveyProgress;
    public final TextView surveyText;

    public abstract void setPlacementSurveyQuestionsViewModel(PlacementSurveyQuestionsViewModel placementSurveyQuestionsViewModel);

    protected FragmentPlacementSurveyQuestionsBinding(Object _bindingComponent, View _root, int _localFieldCount, MaterialButton backBtn, View btnSpacer, LinearLayout descriptiveAnswerLyt, TextInputEditText etDescriptive, MaterialButton finishBtn, TextInputLayout mtDescriptive, LinearLayout multipleAnswerLyt, MaterialButton nextBtn, TextView placementSurveyQuestion, TextView placementSurveyQuestionNo, TextView questionTv, RadioGroup rgOptions, RecyclerView rvQuestionNo, TextView subTv, ProgressBar surveyProgress, TextView surveyText) {
        super(_bindingComponent, _root, _localFieldCount);
        this.backBtn = backBtn;
        this.btnSpacer = btnSpacer;
        this.descriptiveAnswerLyt = descriptiveAnswerLyt;
        this.etDescriptive = etDescriptive;
        this.finishBtn = finishBtn;
        this.mtDescriptive = mtDescriptive;
        this.multipleAnswerLyt = multipleAnswerLyt;
        this.nextBtn = nextBtn;
        this.placementSurveyQuestion = placementSurveyQuestion;
        this.placementSurveyQuestionNo = placementSurveyQuestionNo;
        this.questionTv = questionTv;
        this.rgOptions = rgOptions;
        this.rvQuestionNo = rvQuestionNo;
        this.subTv = subTv;
        this.surveyProgress = surveyProgress;
        this.surveyText = surveyText;
    }

    public PlacementSurveyQuestionsViewModel getPlacementSurveyQuestionsViewModel() {
        return this.mPlacementSurveyQuestionsViewModel;
    }

    public static FragmentPlacementSurveyQuestionsBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPlacementSurveyQuestionsBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (FragmentPlacementSurveyQuestionsBinding) ViewDataBinding.inflateInternal(inflater, R.layout.fragment_placement_survey_questions, root, attachToRoot, component);
    }

    public static FragmentPlacementSurveyQuestionsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPlacementSurveyQuestionsBinding inflate(LayoutInflater inflater, Object component) {
        return (FragmentPlacementSurveyQuestionsBinding) ViewDataBinding.inflateInternal(inflater, R.layout.fragment_placement_survey_questions, null, false, component);
    }

    public static FragmentPlacementSurveyQuestionsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPlacementSurveyQuestionsBinding bind(View view, Object component) {
        return (FragmentPlacementSurveyQuestionsBinding) bind(component, view, R.layout.fragment_placement_survey_questions);
    }
}