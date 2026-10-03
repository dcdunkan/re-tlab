package in.etuwa.app.ui.survey.posurvey.questions;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.survey.posurvey.PoQuestions;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: POSurveyQuestionsAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class POSurveyQuestionsAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private SurveyCallBack listener;
    private final ArrayList<PoQuestions> surveyList = new ArrayList<>();

    /* JADX INFO: compiled from: POSurveyQuestionsAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lin/etuwa/app/ui/survey/posurvey/questions/POSurveyQuestionsAdapter$SurveyCallBack;", "", "onRadioBtnClicked", "", CommonCssConstants.POSITION, "", "id", "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface SurveyCallBack {
        void onRadioBtnClicked(int position, String id);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…mpty_view, parent, false)");
            return new EmptyViewHolder(viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_course_survey_questions, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …questions, parent, false)");
            return new ViewHolder(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "from(parent.context).inf…  false\n                )");
        return new EmptyViewHolder(viewInflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.surveyList.size() > 0) {
            return this.surveyList.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.surveyList.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: POSurveyQuestionsAdapter.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0017R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0007*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0007*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lin/etuwa/app/ui/survey/posurvey/questions/POSurveyQuestionsAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/survey/posurvey/questions/POSurveyQuestionsAdapter;Landroid/view/View;)V", "option1", "Landroid/widget/RadioButton;", "kotlin.jvm.PlatformType", "option2", "option3", "option4", "option5", "questionNumber", "Landroid/widget/TextView;", "questionTv", "radioBtn", "Landroid/widget/RadioGroup;", "requiredTv", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final RadioButton option1;
        private final RadioButton option2;
        private final RadioButton option3;
        private final RadioButton option4;
        private final RadioButton option5;
        private final TextView questionNumber;
        private final TextView questionTv;
        private final RadioGroup radioBtn;
        private final TextView requiredTv;
        final /* synthetic */ POSurveyQuestionsAdapter this$0;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(POSurveyQuestionsAdapter pOSurveyQuestionsAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = pOSurveyQuestionsAdapter;
            this.questionNumber = (TextView) itemView.findViewById(R.id.teacher_survey_question_no);
            this.requiredTv = (TextView) itemView.findViewById(R.id.required_tv);
            this.questionTv = (TextView) itemView.findViewById(R.id.teacher_survey_question);
            this.radioBtn = (RadioGroup) itemView.findViewById(R.id.radio_btn);
            this.option1 = (RadioButton) itemView.findViewById(R.id.option_1);
            this.option2 = (RadioButton) itemView.findViewById(R.id.option_2);
            this.option3 = (RadioButton) itemView.findViewById(R.id.option_3);
            this.option4 = (RadioButton) itemView.findViewById(R.id.option_4);
            this.option5 = (RadioButton) itemView.findViewById(R.id.option_5);
        }

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            super.onBind(position);
            try {
                Object obj = this.this$0.surveyList.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "surveyList[position]");
                final PoQuestions poQuestions = (PoQuestions) obj;
                this.questionNumber.setText("Question " + (position + 1));
                this.questionTv.setText(poQuestions.getQ_name());
                if (poQuestions.getRequired()) {
                    this.requiredTv.setVisibility(0);
                } else {
                    this.requiredTv.setVisibility(8);
                }
                int size = poQuestions.getOptions().size();
                if (size == 2) {
                    this.option1.setVisibility(0);
                    this.option2.setVisibility(0);
                    this.option3.setVisibility(8);
                    this.option4.setVisibility(8);
                    this.option5.setVisibility(8);
                    this.option1.setText(poQuestions.getOptions().get(0).getOption_name());
                    this.option2.setText(poQuestions.getOptions().get(1).getOption_name());
                    if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(0).getOption_id())) {
                        this.option1.setChecked(true);
                        this.option2.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(1).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(true);
                    } else {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                    }
                } else if (size == 3) {
                    this.option1.setVisibility(0);
                    this.option2.setVisibility(0);
                    this.option3.setVisibility(0);
                    this.option4.setVisibility(8);
                    this.option5.setVisibility(8);
                    this.option1.setText(poQuestions.getOptions().get(0).getOption_name());
                    this.option2.setText(poQuestions.getOptions().get(1).getOption_name());
                    this.option3.setText(poQuestions.getOptions().get(2).getOption_name());
                    if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(0).getOption_id())) {
                        this.option1.setChecked(true);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(1).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(true);
                        this.option3.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(2).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(true);
                    } else {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                    }
                } else if (size == 4) {
                    this.option1.setVisibility(0);
                    this.option2.setVisibility(0);
                    this.option3.setVisibility(0);
                    this.option4.setVisibility(0);
                    this.option5.setVisibility(8);
                    this.option1.setText(poQuestions.getOptions().get(0).getOption_name());
                    this.option2.setText(poQuestions.getOptions().get(1).getOption_name());
                    this.option3.setText(poQuestions.getOptions().get(2).getOption_name());
                    this.option4.setText(poQuestions.getOptions().get(3).getOption_name());
                    if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(0).getOption_id())) {
                        this.option1.setChecked(true);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(1).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(true);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(2).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(true);
                        this.option4.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(3).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(true);
                    } else {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                    }
                } else if (size == 5) {
                    this.option1.setVisibility(0);
                    this.option2.setVisibility(0);
                    this.option3.setVisibility(0);
                    this.option4.setVisibility(0);
                    this.option5.setVisibility(0);
                    this.option1.setText(poQuestions.getOptions().get(0).getOption_name());
                    this.option2.setText(poQuestions.getOptions().get(1).getOption_name());
                    this.option3.setText(poQuestions.getOptions().get(2).getOption_name());
                    this.option4.setText(poQuestions.getOptions().get(3).getOption_name());
                    this.option5.setText(poQuestions.getOptions().get(4).getOption_name());
                    String answer = poQuestions.getAnswer();
                    if (Intrinsics.areEqual(answer, "")) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(answer, poQuestions.getOptions().get(0).getOption_id())) {
                        this.option1.setChecked(true);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(answer, poQuestions.getOptions().get(1).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(true);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(answer, poQuestions.getOptions().get(2).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(true);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(answer, poQuestions.getOptions().get(3).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(true);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(answer, poQuestions.getOptions().get(4).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(true);
                    }
                }
                this.radioBtn.setOnCheckedChangeListener(null);
                if (poQuestions.getOptions().size() == 5) {
                    if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(0).getOption_id())) {
                        this.option1.setChecked(true);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(1).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(true);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(2).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(true);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(3).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(true);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(4).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(true);
                    } else {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    }
                } else if (poQuestions.getOptions().size() == 4) {
                    if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(0).getOption_id())) {
                        this.option1.setChecked(true);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(1).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(true);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(2).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(true);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(3).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(true);
                        this.option5.setChecked(false);
                    } else {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    }
                } else if (poQuestions.getOptions().size() == 3) {
                    if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(0).getOption_id())) {
                        this.option1.setChecked(true);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(1).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(true);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(2).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(true);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    }
                } else if (poQuestions.getOptions().size() == 2) {
                    if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(0).getOption_id())) {
                        this.option1.setChecked(true);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else if (Intrinsics.areEqual(poQuestions.getAnswer(), poQuestions.getOptions().get(1).getOption_id())) {
                        this.option1.setChecked(false);
                        this.option2.setChecked(true);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    } else {
                        this.option1.setChecked(false);
                        this.option2.setChecked(false);
                        this.option3.setChecked(false);
                        this.option4.setChecked(false);
                        this.option5.setChecked(false);
                    }
                }
                RadioGroup radioGroup = this.radioBtn;
                final POSurveyQuestionsAdapter pOSurveyQuestionsAdapter = this.this$0;
                radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: in.etuwa.app.ui.survey.posurvey.questions.POSurveyQuestionsAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.widget.RadioGroup.OnCheckedChangeListener
                    public final void onCheckedChanged(RadioGroup radioGroup2, int i) {
                        POSurveyQuestionsAdapter.ViewHolder.onBind$lambda$0(this.f$0, poQuestions, pOSurveyQuestionsAdapter, position, radioGroup2, i);
                    }
                });
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(ViewHolder this$0, PoQuestions surveyList, POSurveyQuestionsAdapter this$1, int i, RadioGroup radioGroup, int i2) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(surveyList, "$surveyList");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Intrinsics.checkNotNullParameter(radioGroup, "<anonymous parameter 0>");
            if (this$0.option1.isChecked()) {
                surveyList.setAnswer(surveyList.getOptions().get(0).getOption_id());
                SurveyCallBack surveyCallBack = this$1.listener;
                if (surveyCallBack != null) {
                    surveyCallBack.onRadioBtnClicked(i, surveyList.getOptions().get(0).getOption_id());
                    return;
                }
                return;
            }
            if (this$0.option2.isChecked()) {
                SurveyCallBack surveyCallBack2 = this$1.listener;
                if (surveyCallBack2 != null) {
                    surveyCallBack2.onRadioBtnClicked(i, surveyList.getOptions().get(1).getOption_id());
                }
                surveyList.setAnswer(surveyList.getOptions().get(1).getOption_id());
                return;
            }
            if (this$0.option3.isChecked()) {
                SurveyCallBack surveyCallBack3 = this$1.listener;
                if (surveyCallBack3 != null) {
                    surveyCallBack3.onRadioBtnClicked(i, surveyList.getOptions().get(2).getOption_id());
                }
                surveyList.setAnswer(surveyList.getOptions().get(2).getOption_id());
                return;
            }
            if (this$0.option4.isChecked()) {
                SurveyCallBack surveyCallBack4 = this$1.listener;
                if (surveyCallBack4 != null) {
                    surveyCallBack4.onRadioBtnClicked(i, surveyList.getOptions().get(3).getOption_id());
                }
                surveyList.setAnswer(surveyList.getOptions().get(3).getOption_id());
                return;
            }
            if (this$0.option5.isChecked()) {
                SurveyCallBack surveyCallBack5 = this$1.listener;
                if (surveyCallBack5 != null) {
                    surveyCallBack5.onRadioBtnClicked(i, surveyList.getOptions().get(4).getOption_id());
                }
                surveyList.setAnswer(surveyList.getOptions().get(4).getOption_id());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void addItems(ArrayList<PoQuestions> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.surveyList.clear();
        this.surveyList.addAll(list);
        notifyDataSetChanged();
    }

    public final ArrayList<PoQuestions> getItems() {
        return this.surveyList;
    }

    public final void setSurveyCallBack(POSurveyQuestionsFragment context) {
        this.listener = context;
    }
}