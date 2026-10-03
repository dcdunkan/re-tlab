package in.etuwa.app.ui.survey.teachersurvey.teachersurveyquestions;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TeacherSurveyQuestionAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TeacherSurveyQuestionAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private Integer i;
    private boolean isReady;
    private boolean isSurveyFlag;
    private Integer j;
    private SurveyCallBack listener;
    private final ArrayList<String> questionNo = new ArrayList<>();
    private final ArrayList<String> manQstn = new ArrayList<>();
    private ArrayList<String> attendedOrNot = new ArrayList<>();

    /* JADX INFO: compiled from: TeacherSurveyQuestionAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lin/etuwa/app/ui/survey/teachersurvey/teachersurveyquestions/TeacherSurveyQuestionAdapter$SurveyCallBack;", "", "doTheSurvey", "", "qNo", "", "j", "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface SurveyCallBack {
        void doTheSurvey(String qNo, int j);
    }

    /* JADX INFO: renamed from: isReady, reason: from getter */
    public final boolean getIsReady() {
        return this.isReady;
    }

    public final void setReady(boolean z) {
        this.isReady = z;
    }

    /* JADX INFO: renamed from: isSurveyFlag, reason: from getter */
    public final boolean getIsSurveyFlag() {
        return this.isSurveyFlag;
    }

    public final void setSurveyFlag(boolean z) {
        this.isSurveyFlag = z;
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
        if (!this.questionNo.isEmpty()) {
            return this.questionNo.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.questionNo.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: TeacherSurveyQuestionAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0014J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lin/etuwa/app/ui/survey/teachersurvey/teachersurveyquestions/TeacherSurveyQuestionAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/survey/teachersurvey/teachersurveyquestions/TeacherSurveyQuestionAdapter;Landroid/view/View;)V", "questionNumber", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final TextView questionNumber;
        final /* synthetic */ TeacherSurveyQuestionAdapter this$0;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(TeacherSurveyQuestionAdapter teacherSurveyQuestionAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = teacherSurveyQuestionAdapter;
            this.questionNumber = (TextView) itemView.findViewById(R.id.question_tv);
        }

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            super.onBind(position);
            try {
                this.questionNumber.setText(String.valueOf(position + 1));
                this.questionNumber.setAlpha(this.this$0.getIsReady() ? 1.0f : 0.4f);
                this.questionNumber.setClickable(this.this$0.getIsReady());
                Integer num = this.this$0.i;
                if (num == null || position != num.intValue()) {
                    Integer num2 = this.this$0.i;
                    Intrinsics.checkNotNull(num2);
                    if (position < num2.intValue() || !Intrinsics.areEqual(this.this$0.attendedOrNot.get(position), "NOT")) {
                        boolean z = !Intrinsics.areEqual(this.this$0.questionNo.get(position), "");
                        boolean zAreEqual = Intrinsics.areEqual(this.this$0.manQstn.get(position), "true");
                        if (z) {
                            this.questionNumber.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#43A047")));
                            this.questionNumber.setTextColor(-1);
                        } else if (zAreEqual) {
                            this.questionNumber.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#EF5350")));
                            this.questionNumber.setTextColor(-1);
                        } else {
                            this.questionNumber.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFB300")));
                            this.questionNumber.setTextColor(-1);
                        }
                    } else {
                        this.questionNumber.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#EEEEEE")));
                        this.questionNumber.setTextColor(Color.parseColor("#9E9E9E"));
                    }
                } else {
                    this.questionNumber.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#545996")));
                    this.questionNumber.setTextColor(-1);
                }
                TextView textView = this.questionNumber;
                final TeacherSurveyQuestionAdapter teacherSurveyQuestionAdapter = this.this$0;
                textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.survey.teachersurvey.teachersurveyquestions.TeacherSurveyQuestionAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TeacherSurveyQuestionAdapter.ViewHolder.onBind$lambda$1(teacherSurveyQuestionAdapter, this, position, view);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x0087  */
        /* JADX WARN: Code duplicated, block: B:32:0x009e  */
        public static final void onBind$lambda$1(TeacherSurveyQuestionAdapter this$0, ViewHolder this$1, int i, View view) {
            IntRange intRangeUntil;
            Integer next;
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (this$0.getIsReady()) {
                Integer num = this$0.i;
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (this$0.getIsSurveyFlag() && i != iIntValue) {
                        if (i > iIntValue) {
                            intRangeUntil = RangesKt.until(iIntValue, i);
                        } else {
                            intRangeUntil = RangesKt.until(i, iIntValue);
                        }
                        Iterator<Integer> it = intRangeUntil.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            int iIntValue2 = next.intValue();
                            if (Intrinsics.areEqual(CollectionsKt.getOrNull(this$0.manQstn, iIntValue2), "true")) {
                                String str = (String) CollectionsKt.getOrNull(this$0.questionNo, iIntValue2);
                                if (str == null) {
                                    z2 = false;
                                } else {
                                    if (str.length() == 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                }
                                if (z2 && Intrinsics.areEqual(CollectionsKt.getOrNull(this$0.attendedOrNot, iIntValue2), "NOT")) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                        } while (!z);
                        Integer num2 = next;
                        if (num2 != null) {
                            Toast.makeText(this$1.itemView.getContext(), "Question " + (num2.intValue() + 1) + " is mandatory. Please answer and save it before jumping.", 0).show();
                            return;
                        }
                    }
                    Integer num3 = this$0.j;
                    if (num3 != null) {
                        int iIntValue3 = num3.intValue();
                        this$0.i = Integer.valueOf(i);
                        SurveyCallBack surveyCallBack = this$0.listener;
                        if (surveyCallBack != null) {
                            surveyCallBack.doTheSurvey(String.valueOf(this$0.i), iIntValue3);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            Toast.makeText(this$1.itemView.getContext(), "Please wait...", 0).show();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void addItems(List<String> list, int i, List<String> mandatory, List<String> attendedOrNot, int j) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(mandatory, "mandatory");
        Intrinsics.checkNotNullParameter(attendedOrNot, "attendedOrNot");
        this.i = Integer.valueOf(i);
        this.j = Integer.valueOf(j);
        this.questionNo.clear();
        this.questionNo.addAll(list);
        this.manQstn.clear();
        this.manQstn.addAll(mandatory);
        this.attendedOrNot.clear();
        this.attendedOrNot.addAll(attendedOrNot);
        notifyDataSetChanged();
    }

    public final void setSurveyCallBack(TeacherSurveyQuestionFragment context) {
        this.listener = context;
    }
}