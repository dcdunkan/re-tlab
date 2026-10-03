package in.etuwa.app.ui.subjectregistration;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.subjectregistration.SubjectRegistration;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubjectRegistrationAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SubjectRegistrationAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private RegListCallBack listener;
    private final ArrayList<SubjectRegistration> regList = new ArrayList<>();

    /* JADX INFO: compiled from: SubjectRegistrationAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lin/etuwa/app/ui/subjectregistration/SubjectRegistrationAdapter$RegListCallBack;", "", "onStatusClick", "", CommonCssConstants.POSITION, "", "onViewClick", "id", "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface RegListCallBack {
        void onStatusClick(int position);

        void onViewClick(String id);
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
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_sub_reg_list, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …_reg_list, parent, false)");
            return new ViewHolder(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "from(parent.context).inf…  false\n                )");
        return new EmptyViewHolder(viewInflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.regList.size() > 0) {
            return this.regList.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.regList.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: SubjectRegistrationAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lin/etuwa/app/ui/subjectregistration/SubjectRegistrationAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/subjectregistration/SubjectRegistrationAdapter;Landroid/view/View;)V", "appliedFor", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "category", "date", "statusBtn", "viewBtn", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final TextView appliedFor;
        private final TextView category;
        private final TextView date;
        private final TextView statusBtn;
        final /* synthetic */ SubjectRegistrationAdapter this$0;
        private final TextView viewBtn;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(SubjectRegistrationAdapter subjectRegistrationAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = subjectRegistrationAdapter;
            this.viewBtn = (TextView) itemView.findViewById(R.id.view_btn);
            this.statusBtn = (TextView) itemView.findViewById(R.id.status_btn);
            this.appliedFor = (TextView) itemView.findViewById(R.id.applied_from);
            this.category = (TextView) itemView.findViewById(R.id.sem_category);
            this.date = (TextView) itemView.findViewById(R.id.sem_date);
        }

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            super.onBind(position);
            try {
                Object obj = this.this$0.regList.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "regList[position]");
                final SubjectRegistration subjectRegistration = (SubjectRegistration) obj;
                this.appliedFor.setText(subjectRegistration.getSemester());
                this.category.setText(subjectRegistration.getCategory());
                this.date.setText(subjectRegistration.getAdded_at());
                TextView textView = this.viewBtn;
                final SubjectRegistrationAdapter subjectRegistrationAdapter = this.this$0;
                textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.subjectregistration.SubjectRegistrationAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SubjectRegistrationAdapter.ViewHolder.onBind$lambda$0(subjectRegistrationAdapter, subjectRegistration, view);
                    }
                });
                TextView textView2 = this.statusBtn;
                final SubjectRegistrationAdapter subjectRegistrationAdapter2 = this.this$0;
                textView2.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.subjectregistration.SubjectRegistrationAdapter$ViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SubjectRegistrationAdapter.ViewHolder.onBind$lambda$1(subjectRegistrationAdapter2, position, view);
                    }
                });
            } catch (Exception unused) {
                System.out.println((Object) "");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(SubjectRegistrationAdapter this$0, SubjectRegistration list, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(list, "$list");
            RegListCallBack regListCallBack = this$0.listener;
            if (regListCallBack != null) {
                regListCallBack.onViewClick(list.getId());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$1(SubjectRegistrationAdapter this$0, int i, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            RegListCallBack regListCallBack = this$0.listener;
            if (regListCallBack != null) {
                regListCallBack.onStatusClick(i);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void addItems(ArrayList<SubjectRegistration> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.regList.clear();
        this.regList.addAll(list);
        notifyDataSetChanged();
    }

    public final void setRegListCallBack(SubjectRegistrationFragment context) {
        this.listener = context;
    }
}