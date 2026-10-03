package in.etuwa.app.ui.newquiz;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.quiz.list.Quiz;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewQuizAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class NewQuizAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private QuizInteraction listener;
    private final ArrayList<Quiz> quiz = new ArrayList<>();

    /* JADX INFO: compiled from: NewQuizAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lin/etuwa/app/ui/newquiz/NewQuizAdapter$QuizInteraction;", "", "apply", "", "id", "", "attemptQuiz", "viewResult", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface QuizInteraction {
        void apply(String id);

        void attemptQuiz(String id);

        void viewResult(String id);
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
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_quiz, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   ….row_quiz, parent, false)");
            return new ViewHolder(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "from(parent.context).inf…  false\n                )");
        return new EmptyViewHolder(viewInflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.quiz.size() > 0) {
            return this.quiz.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.quiz.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: NewQuizAdapter.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lin/etuwa/app/ui/newquiz/NewQuizAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/newquiz/NewQuizAdapter;Landroid/view/View;)V", "endTime", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "quizBtn", "Landroidx/cardview/widget/CardView;", "quizBtnTv", "quizName", "quizText", "quizType", "startTime", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final TextView endTime;
        private final CardView quizBtn;
        private final TextView quizBtnTv;
        private final TextView quizName;
        private final TextView quizText;
        private final TextView quizType;
        private final TextView startTime;
        final /* synthetic */ NewQuizAdapter this$0;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(NewQuizAdapter newQuizAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = newQuizAdapter;
            this.quizName = (TextView) itemView.findViewById(R.id.quiz_name);
            this.quizType = (TextView) itemView.findViewById(R.id.quiz_type);
            this.startTime = (TextView) itemView.findViewById(R.id.quiz_start_time);
            this.endTime = (TextView) itemView.findViewById(R.id.quiz_end_time);
            this.quizText = (TextView) itemView.findViewById(R.id.quiz_text);
            this.quizBtn = (CardView) itemView.findViewById(R.id.quiz_btn);
            this.quizBtnTv = (TextView) itemView.findViewById(R.id.quiz_btn_tv);
        }

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(int position) {
            super.onBind(position);
            try {
                Object obj = this.this$0.quiz.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "quiz[position]");
                final Quiz quiz = (Quiz) obj;
                this.quizName.setText(quiz.getName());
                this.quizType.setText(quiz.getTypeText());
                this.startTime.setText("Start Time : " + quiz.getStartTime());
                this.endTime.setText("End Time : " + quiz.getEndTime());
                if (quiz.isResultPublished()) {
                    this.quizBtnTv.setText("View Result");
                    this.quizBtn.setVisibility(0);
                    this.quizText.setVisibility(8);
                } else if (quiz.isStarted() && !quiz.isOnGoing()) {
                    this.quizText.setText("Quiz/Viva Over");
                    this.quizBtn.setVisibility(8);
                    this.quizText.setVisibility(0);
                } else if (quiz.isStarted() && quiz.isOnGoing()) {
                    if (quiz.isCompleted()) {
                        this.quizText.setText("Completed");
                        this.quizBtn.setVisibility(8);
                        this.quizText.setVisibility(0);
                    } else {
                        this.quizBtnTv.setText("Attempt");
                        this.quizBtn.setVisibility(0);
                        this.quizText.setVisibility(8);
                    }
                } else if (!quiz.isStarted() && !quiz.isOnGoing()) {
                    this.quizText.setText("Not Started");
                    this.quizBtn.setVisibility(8);
                    this.quizText.setVisibility(0);
                } else {
                    this.quizBtnTv.setText("Quiz/Viva Over");
                    this.quizBtn.setVisibility(0);
                    this.quizText.setVisibility(8);
                }
                CardView cardView = this.quizBtn;
                if (cardView != null) {
                    final NewQuizAdapter newQuizAdapter = this.this$0;
                    cardView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.newquiz.NewQuizAdapter$ViewHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            NewQuizAdapter.ViewHolder.onBind$lambda$0(quiz, newQuizAdapter, view);
                        }
                    });
                }
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(Quiz quiz, NewQuizAdapter this$0, View view) {
            Intrinsics.checkNotNullParameter(quiz, "$quiz");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (quiz.isResultPublished()) {
                QuizInteraction quizInteraction = this$0.listener;
                if (quizInteraction != null) {
                    quizInteraction.viewResult(quiz.getId());
                    return;
                }
                return;
            }
            QuizInteraction quizInteraction2 = this$0.listener;
            if (quizInteraction2 != null) {
                quizInteraction2.attemptQuiz(quiz.getId());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void addItems(ArrayList<Quiz> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.quiz.clear();
        this.quiz.addAll(list);
        notifyDataSetChanged();
    }

    public final void setQuizInteraction(NewQuizFragment context) {
        this.listener = context;
    }
}