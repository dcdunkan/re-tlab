package in.etuwa.app.ui.examregistration.examsubjects.register;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.itextpdf.forms.xfdf.XfdfConstants;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.examregister.ExamCourse;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialogKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ExamRegisterAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ExamRegisterAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private String baseUrl;
    private Context context;
    private boolean isSelectionLocked;
    private CallBack listener;
    private int total;
    private final ArrayList<ExamCourse> list = new ArrayList<>();
    private List<String> selected = new ArrayList();
    private List<String> selectedTotal = new ArrayList();

    /* JADX INFO: compiled from: ExamRegisterAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J$\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\t"}, d2 = {"Lin/etuwa/app/ui/examregistration/examsubjects/register/ExamRegisterAdapter$CallBack;", "", "updateSelected", "", "sel", "", "", FeeConfirmDialogKt.ARG_TOTAL, "updateSelected2", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface CallBack {
        void updateSelected(List<String> sel, List<String> total);

        void updateSelected2(List<String> sel, List<String> total);
    }

    public final List<String> getSelected() {
        return this.selected;
    }

    public final void setSelected(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selected = list;
    }

    public final List<String> getSelectedTotal() {
        return this.selectedTotal;
    }

    public final void setSelectedTotal(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selectedTotal = list;
    }

    public final int getTotal() {
        return this.total;
    }

    public final void setTotal(int i) {
        this.total = i;
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final void setBaseUrl(String str) {
        this.baseUrl = str;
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
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_exam_update, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …am_update, parent, false)");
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

    /* JADX INFO: compiled from: ExamRegisterAdapter.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0007*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lin/etuwa/app/ui/examregistration/examsubjects/register/ExamRegisterAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/examregistration/examsubjects/register/ExamRegisterAdapter;Landroid/view/View;)V", "amount", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "checkBox", "Landroid/widget/CheckBox;", "concession", "statusLyt", "Landroid/widget/LinearLayout;", "subjectHead", "type", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final TextView amount;
        private final CheckBox checkBox;
        private final TextView concession;
        private final LinearLayout statusLyt;
        private final TextView subjectHead;
        final /* synthetic */ ExamRegisterAdapter this$0;
        private final TextView type;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ExamRegisterAdapter examRegisterAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = examRegisterAdapter;
            this.subjectHead = (TextView) itemView.findViewById(R.id.exam_sub_head);
            this.type = (TextView) itemView.findViewById(R.id.exam_type);
            this.concession = (TextView) itemView.findViewById(R.id.exam_concession);
            this.amount = (TextView) itemView.findViewById(R.id.exam_amount);
            this.statusLyt = (LinearLayout) itemView.findViewById(R.id.status_lyt);
            this.checkBox = (CheckBox) itemView.findViewById(R.id.exam_check_box);
        }

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            super.onBind(position);
            try {
                Object obj = this.this$0.list.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "list[position]");
                final ExamCourse examCourse = (ExamCourse) obj;
                this.subjectHead.setText(examCourse.getCourse());
                this.type.setText(examCourse.getType());
                this.concession.setText(examCourse.is_eligible());
                this.statusLyt.setVisibility(8);
                this.amount.setText(examCourse.getAmount());
                if (this.this$0.isSelectionLocked) {
                    examCourse.set_selected(true);
                    this.checkBox.setChecked(true);
                    this.checkBox.setEnabled(false);
                    this.checkBox.setClickable(false);
                } else {
                    this.checkBox.setChecked(examCourse.is_selected());
                    this.checkBox.setEnabled(true);
                    this.checkBox.setClickable(true);
                }
                CheckBox checkBox = this.checkBox;
                if (checkBox != null) {
                    final ExamRegisterAdapter examRegisterAdapter = this.this$0;
                    checkBox.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.examregistration.examsubjects.register.ExamRegisterAdapter$ViewHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ExamRegisterAdapter.ViewHolder.onBind$lambda$0(examRegisterAdapter, this, examCourse, position, view);
                        }
                    });
                }
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(ExamRegisterAdapter this$0, ViewHolder this$1, ExamCourse exam, int i, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Intrinsics.checkNotNullParameter(exam, "$exam");
            if (this$0.isSelectionLocked) {
                this$1.checkBox.setChecked(true);
                return;
            }
            if (this$1.checkBox.isChecked()) {
                exam.set_selected(true);
                if (i < this$0.getSelected().size()) {
                    this$0.getSelected().set(i, "true");
                }
                if (i < this$0.getSelectedTotal().size()) {
                    List<String> selectedTotal = this$0.getSelectedTotal();
                    String amount = exam.getAmount();
                    selectedTotal.set(i, amount != null ? amount : "0");
                }
                String baseUrl = this$0.getBaseUrl();
                if (!(baseUrl != null && StringsKt.contains$default((CharSequence) baseUrl, (CharSequence) "sbce", false, 2, (Object) null))) {
                    String baseUrl2 = this$0.getBaseUrl();
                    if (!(baseUrl2 != null && StringsKt.contains$default((CharSequence) baseUrl2, (CharSequence) "mvjce", false, 2, (Object) null))) {
                        CallBack callBack = this$0.listener;
                        if (callBack != null) {
                            callBack.updateSelected(this$0.getSelected(), this$0.getSelectedTotal());
                            return;
                        }
                        return;
                    }
                }
                CallBack callBack2 = this$0.listener;
                if (callBack2 != null) {
                    callBack2.updateSelected2(this$0.getSelected(), this$0.getSelectedTotal());
                    return;
                }
                return;
            }
            exam.set_selected(false);
            if (i < this$0.getSelected().size()) {
                this$0.getSelected().set(i, "false");
            }
            if (i < this$0.getSelectedTotal().size()) {
                this$0.getSelectedTotal().set(i, "0");
            }
            String baseUrl3 = this$0.getBaseUrl();
            if (!(baseUrl3 != null && StringsKt.contains$default((CharSequence) baseUrl3, (CharSequence) "sbce", false, 2, (Object) null))) {
                String baseUrl4 = this$0.getBaseUrl();
                if (!(baseUrl4 != null && StringsKt.contains$default((CharSequence) baseUrl4, (CharSequence) "mvjce", false, 2, (Object) null))) {
                    CallBack callBack3 = this$0.listener;
                    if (callBack3 != null) {
                        callBack3.updateSelected(this$0.getSelected(), this$0.getSelectedTotal());
                        return;
                    }
                    return;
                }
            }
            CallBack callBack4 = this$0.listener;
            if (callBack4 != null) {
                callBack4.updateSelected2(this$0.getSelected(), this$0.getSelectedTotal());
            }
        }
    }

    public final void setCallBack(ExamRegisterFragment context) {
        this.listener = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void addItems(ArrayList<ExamCourse> _list, String baseUrl) {
        Intrinsics.checkNotNullParameter(_list, "_list");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        this.selectedTotal.clear();
        this.selected.clear();
        this.baseUrl = baseUrl;
        this.list.clear();
        this.list.addAll(_list);
        int size = this.list.size();
        for (int i = 0; i < size; i++) {
            this.list.get(i).set_selected(true);
            this.selected.add("true");
            List<String> list = this.selectedTotal;
            String amount = this.list.get(i).getAmount();
            if (amount == null) {
                amount = "0";
            }
            list.add(amount);
        }
        notifyDataSetChanged();
    }

    public final ArrayList<ExamCourse> getItems() {
        return this.list;
    }

    public final void setSelectionLocked(boolean locked) {
        this.isSelectionLocked = locked;
        if (locked) {
            int size = this.list.size();
            for (int i = 0; i < size; i++) {
                this.list.get(i).set_selected(true);
                if (i < this.selected.size()) {
                    this.selected.set(i, "true");
                }
                if (i < this.selectedTotal.size()) {
                    List<String> list = this.selectedTotal;
                    String amount = this.list.get(i).getAmount();
                    if (amount == null) {
                        amount = "0";
                    }
                    list.set(i, amount);
                }
            }
        }
        notifyDataSetChanged();
    }

    public final void selectAll(boolean check) {
        String amount;
        if (!this.isSelectionLocked || check) {
            int size = this.list.size();
            for (int i = 0; i < size; i++) {
                this.list.get(i).set_selected(check);
                if (i < this.selected.size()) {
                    this.selected.set(i, check ? "true" : "false");
                    List<String> list = this.selectedTotal;
                    String str = "0";
                    if (check && (amount = this.list.get(i).getAmount()) != null) {
                        str = amount;
                    }
                    list.set(i, str);
                }
            }
            notifyDataSetChanged();
        }
    }
}