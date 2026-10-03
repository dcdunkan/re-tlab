package in.etuwa.app.ui.examregistration.revaluation;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.examregister.Revaluation;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import in.etuwa.app.ui.examregistration.ExamRegistrationMainNewFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RevaluationAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RevaluationAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private Context context;
    private CallBack listener;
    private final ArrayList<Revaluation> list = new ArrayList<>();
    private List<String> revaluationPosition = new ArrayList();
    private List<String> answerSheetPosition = new ArrayList();

    /* JADX INFO: compiled from: RevaluationAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\b"}, d2 = {"Lin/etuwa/app/ui/examregistration/revaluation/RevaluationAdapter$CallBack;", "", "updateSelected", "", "revaluationSel", "", "", "answerSheetSel", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface CallBack {
        void updateSelected(List<String> revaluationSel, List<String> answerSheetSel);
    }

    public final List<String> getRevaluationPosition() {
        return this.revaluationPosition;
    }

    public final void setRevaluationPosition(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.revaluationPosition = list;
    }

    public final List<String> getAnswerSheetPosition() {
        return this.answerSheetPosition;
    }

    public final void setAnswerSheetPosition(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.answerSheetPosition = list;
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
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_revaluation, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …valuation, parent, false)");
            return new ViewHolder(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "from(parent.context).inf…  false\n                )");
        return new EmptyViewHolder(viewInflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.list.size() > 0) {
            return this.list.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.list.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: RevaluationAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lin/etuwa/app/ui/examregistration/revaluation/RevaluationAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/examregistration/revaluation/RevaluationAdapter;Landroid/view/View;)V", "answerSheetCopyCB", "Landroid/widget/CheckBox;", "kotlin.jvm.PlatformType", "answerSheetCopyCV", "Landroidx/cardview/widget/CardView;", "grade", "Landroid/widget/TextView;", "revatuationCB", "revatuationCV", "subjectHead", "type", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final CheckBox answerSheetCopyCB;
        private final CardView answerSheetCopyCV;
        private final TextView grade;
        private final CheckBox revatuationCB;
        private final CardView revatuationCV;
        private final TextView subjectHead;
        final /* synthetic */ RevaluationAdapter this$0;
        private final TextView type;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RevaluationAdapter revaluationAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = revaluationAdapter;
            this.subjectHead = (TextView) itemView.findViewById(R.id.exam_sub_head);
            this.type = (TextView) itemView.findViewById(R.id.exam_type);
            this.grade = (TextView) itemView.findViewById(R.id.exam_grade);
            this.revatuationCB = (CheckBox) itemView.findViewById(R.id.revaluation_check_box);
            this.answerSheetCopyCB = (CheckBox) itemView.findViewById(R.id.answer_sheet_check_box);
            this.revatuationCV = (CardView) itemView.findViewById(R.id.revaluation_cv);
            this.answerSheetCopyCV = (CardView) itemView.findViewById(R.id.answer_script_cv);
        }

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            super.onBind(position);
            try {
                Object obj = this.this$0.list.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "list[position]");
                Revaluation revaluation = (Revaluation) obj;
                this.subjectHead.setText(revaluation.getCourse());
                this.type.setText(revaluation.getType());
                this.grade.setText(revaluation.getGrade());
                this.this$0.getRevaluationPosition().add(position, "0");
                this.this$0.getAnswerSheetPosition().add(position, "0");
                if (StringsKt.contains$default((CharSequence) revaluation.getStatus(), (CharSequence) "revaluation", false, 2, (Object) null)) {
                    CardView cardView = this.revatuationCV;
                    if (cardView != null) {
                        cardView.setVisibility(0);
                    }
                    CardView cardView2 = this.answerSheetCopyCV;
                    if (cardView2 != null) {
                        cardView2.setVisibility(8);
                    }
                } else if (StringsKt.contains$default((CharSequence) revaluation.getStatus(), (CharSequence) "both", false, 2, (Object) null)) {
                    CardView cardView3 = this.revatuationCV;
                    if (cardView3 != null) {
                        cardView3.setVisibility(0);
                    }
                    CardView cardView4 = this.answerSheetCopyCV;
                    if (cardView4 != null) {
                        cardView4.setVisibility(0);
                    }
                } else {
                    CardView cardView5 = this.revatuationCV;
                    if (cardView5 != null) {
                        cardView5.setVisibility(8);
                    }
                    CardView cardView6 = this.answerSheetCopyCV;
                    if (cardView6 != null) {
                        cardView6.setVisibility(0);
                    }
                }
                CheckBox checkBox = this.revatuationCB;
                if (checkBox != null) {
                    final RevaluationAdapter revaluationAdapter = this.this$0;
                    checkBox.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.examregistration.revaluation.RevaluationAdapter$ViewHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            RevaluationAdapter.ViewHolder.onBind$lambda$0(this.f$0, revaluationAdapter, position, view);
                        }
                    });
                }
                CheckBox checkBox2 = this.answerSheetCopyCB;
                if (checkBox2 != null) {
                    final RevaluationAdapter revaluationAdapter2 = this.this$0;
                    checkBox2.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.examregistration.revaluation.RevaluationAdapter$ViewHolder$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            RevaluationAdapter.ViewHolder.onBind$lambda$1(this.f$0, revaluationAdapter2, position, view);
                        }
                    });
                }
                this.this$0.notifyDataChanged(position);
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(ViewHolder this$0, RevaluationAdapter this$1, int i, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (this$0.revatuationCB.isChecked()) {
                this$1.getRevaluationPosition().set(i, "true");
                CallBack callBack = this$1.listener;
                if (callBack != null) {
                    callBack.updateSelected(this$1.getRevaluationPosition(), this$1.getAnswerSheetPosition());
                    return;
                }
                return;
            }
            this$1.getRevaluationPosition().set(i, "false");
            CallBack callBack2 = this$1.listener;
            if (callBack2 != null) {
                callBack2.updateSelected(this$1.getRevaluationPosition(), this$1.getAnswerSheetPosition());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$1(ViewHolder this$0, RevaluationAdapter this$1, int i, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (this$0.answerSheetCopyCB.isChecked()) {
                this$1.getAnswerSheetPosition().set(i, "true");
                CallBack callBack = this$1.listener;
                if (callBack != null) {
                    callBack.updateSelected(this$1.getRevaluationPosition(), this$1.getAnswerSheetPosition());
                    return;
                }
                return;
            }
            this$1.getAnswerSheetPosition().set(i, "false");
            CallBack callBack2 = this$1.listener;
            if (callBack2 != null) {
                callBack2.updateSelected(this$1.getRevaluationPosition(), this$1.getAnswerSheetPosition());
            }
        }
    }

    public final void setCallBack(RevaluationFragment context) {
        this.listener = context;
    }

    public final void setCallBackNew(ExamRegistrationMainNewFragment context) {
        this.listener = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void notifyDataChanged(int position) {
        notifyItemChanged(position);
    }

    public final void addItems(ArrayList<Revaluation> _list, Context _context) {
        Intrinsics.checkNotNullParameter(_list, "_list");
        Intrinsics.checkNotNullParameter(_context, "_context");
        this.list.clear();
        this.list.addAll(_list);
        this.revaluationPosition.clear();
        this.answerSheetPosition.clear();
        this.context = _context;
        notifyDataSetChanged();
    }
}