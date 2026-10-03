package in.etuwa.app.ui.placement.survey.questions;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.placementsurvey.PlacementQuestion;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PlacementQuestionNumberAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PlacementQuestionNumberAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private int currentIndex;
    private QuestionNumberCallBack listener;
    private final ArrayList<PlacementQuestion> questions = new ArrayList<>();

    /* JADX INFO: compiled from: PlacementQuestionNumberAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lin/etuwa/app/ui/placement/survey/questions/PlacementQuestionNumberAdapter$QuestionNumberCallBack;", "", "onQuestionSelected", "", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface QuestionNumberCallBack {
        void onQuestionSelected(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_question_numbers, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context)\n   …n_numbers, parent, false)");
            return new ViewHolder(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …mpty_view, parent, false)");
        return new EmptyViewHolder(viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (!this.questions.isEmpty()) {
            return this.questions.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.questions.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: PlacementQuestionNumberAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0014J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lin/etuwa/app/ui/placement/survey/questions/PlacementQuestionNumberAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/placement/survey/questions/PlacementQuestionNumberAdapter;Landroid/view/View;)V", "questionNumber", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final TextView questionNumber;
        final /* synthetic */ PlacementQuestionNumberAdapter this$0;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(PlacementQuestionNumberAdapter placementQuestionNumberAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = placementQuestionNumberAdapter;
            this.questionNumber = (TextView) itemView.findViewById(R.id.question_tv);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0059  */
        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            super.onBind(position);
            try {
                Object obj = this.this$0.questions.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "questions[position]");
                PlacementQuestion placementQuestion = (PlacementQuestion) obj;
                this.questionNumber.setText(String.valueOf(position + 1));
                Integer type = placementQuestion.getType();
                boolean z = true;
                if (type == null || type.intValue() != 2 || placementQuestion.getSelectedOptionId() == null) {
                    Integer type2 = placementQuestion.getType();
                    if (type2 != null && type2.intValue() == 1) {
                        String answerText = placementQuestion.getAnswerText();
                        if (answerText == null || StringsKt.isBlank(answerText)) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                }
                if (position == this.this$0.currentIndex) {
                    this.questionNumber.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#545996")));
                    this.questionNumber.setTextColor(-1);
                } else if (z) {
                    this.questionNumber.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#43A047")));
                    this.questionNumber.setTextColor(-1);
                } else {
                    this.questionNumber.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#EEEEEE")));
                    this.questionNumber.setTextColor(Color.parseColor("#9E9E9E"));
                }
                TextView textView = this.questionNumber;
                final PlacementQuestionNumberAdapter placementQuestionNumberAdapter = this.this$0;
                textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementQuestionNumberAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PlacementQuestionNumberAdapter.ViewHolder.onBind$lambda$0(placementQuestionNumberAdapter, position, view);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(PlacementQuestionNumberAdapter this$0, int i, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            QuestionNumberCallBack questionNumberCallBack = this$0.listener;
            if (questionNumberCallBack != null) {
                questionNumberCallBack.onQuestionSelected(i);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void setItems(List<PlacementQuestion> list, int activeIndex) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.questions.clear();
        this.questions.addAll(list);
        this.currentIndex = activeIndex;
        notifyDataSetChanged();
    }

    public final void setCurrentIndex(int index) {
        this.currentIndex = index;
        notifyDataSetChanged();
    }

    public final void setQuestionNumberCallBack(QuestionNumberCallBack callback) {
        this.listener = callback;
    }
}