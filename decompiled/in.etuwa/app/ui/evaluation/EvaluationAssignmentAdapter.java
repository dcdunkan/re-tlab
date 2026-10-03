package in.etuwa.app.ui.evaluation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import at.blogc.android.views.ExpandableTextView;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.card.MaterialCardView;
import com.google.firebase.crashlytics.buildtools.reloc.org.apache.commons.cli.HelpFormatter;
import com.google.firebase.crashlytics.buildtools.reloc.org.apache.http.client.config.CookieSpecs;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.assignment.Assignment;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.ErrorBundle;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: EvaluationAssignmentAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class EvaluationAssignmentAdapter extends RecyclerView.Adapter<BaseViewHolder> implements KoinComponent {
    private final ArrayList<Assignment> assignments;
    private final ArrayList<Assignment> filteredAssignments;
    private Boolean flag;
    private AssignmentListener listener;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;

    /* JADX INFO: compiled from: EvaluationAssignmentAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H&J \u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H&¨\u0006\u000f"}, d2 = {"Lin/etuwa/app/ui/evaluation/EvaluationAssignmentAdapter$AssignmentListener;", "", "checkFileExistence", "", "fileName", "", "flag", "deleteAssignment", "", "id", "downloadFile", "url", CommonCssConstants.POSITION, "", "onPickDoc", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface AssignmentListener {
        boolean checkFileExistence(String fileName, boolean flag);

        void deleteAssignment(String id);

        void downloadFile(String url, int position, boolean flag);

        void onPickDoc(String id);
    }

    public EvaluationAssignmentAdapter() {
        final EvaluationAssignmentAdapter evaluationAssignmentAdapter = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.evaluation.EvaluationAssignmentAdapter$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = evaluationAssignmentAdapter;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = b;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), qualifier2, function0);
            }
        });
        this.assignments = new ArrayList<>();
        this.filteredAssignments = new ArrayList<>();
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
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
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_evaluation_assignments, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …signments, parent, false)");
            return new ViewHolder(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "from(parent.context).inf…mpty_view, parent, false)");
        return new EmptyViewHolder(viewInflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.filteredAssignments.size() > 0) {
            return this.filteredAssignments.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.filteredAssignments.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: EvaluationAssignmentAdapter.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001d\u001a\u00020\u001eH\u0014J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!H\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lin/etuwa/app/ui/evaluation/EvaluationAssignmentAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/evaluation/EvaluationAssignmentAdapter;Landroid/view/View;)V", "assDetailsLayout", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "deleteBtn", "Landroid/widget/TextView;", "deleteCv", "Lcom/google/android/material/card/MaterialCardView;", "detailTV", ErrorBundle.DETAIL_ENTRY, "Lat/blogc/android/views/ExpandableTextView;", "detailsLayout", "downBtn", "downloadCv", "isExpanded", "", "issueDate", "lastDate", "linkTV", "sub", "submittedView", "title", "toggle", "upBtn", "uploadCv", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final LinearLayout assDetailsLayout;
        private final TextView deleteBtn;
        private final MaterialCardView deleteCv;
        private final TextView detailTV;
        private final ExpandableTextView details;
        private final LinearLayout detailsLayout;
        private final TextView downBtn;
        private final MaterialCardView downloadCv;
        private boolean isExpanded;
        private final TextView issueDate;
        private final TextView lastDate;
        private final TextView linkTV;
        private final TextView sub;
        private final View submittedView;
        final /* synthetic */ EvaluationAssignmentAdapter this$0;
        private final TextView title;
        private final TextView toggle;
        private final TextView upBtn;
        private final MaterialCardView uploadCv;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(EvaluationAssignmentAdapter evaluationAssignmentAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = evaluationAssignmentAdapter;
            this.sub = (TextView) itemView.findViewById(R.id.assi_name);
            this.title = (TextView) itemView.findViewById(R.id.assi_title);
            this.issueDate = (TextView) itemView.findViewById(R.id.assi_issue_date);
            this.lastDate = (TextView) itemView.findViewById(R.id.assi_last_date);
            this.downBtn = (TextView) itemView.findViewById(R.id.assi_download);
            this.upBtn = (TextView) itemView.findViewById(R.id.assi_upload);
            this.deleteBtn = (TextView) itemView.findViewById(R.id.delete_assignment);
            this.detailsLayout = (LinearLayout) itemView.findViewById(R.id.assi_detail_layout);
            this.details = (ExpandableTextView) itemView.findViewById(R.id.assi_details);
            this.toggle = (TextView) itemView.findViewById(R.id.assi_toggle);
            this.assDetailsLayout = (LinearLayout) itemView.findViewById(R.id.ass_details_layout);
            this.submittedView = itemView.findViewById(R.id.submitted_view);
            this.detailTV = (TextView) itemView.findViewById(R.id.details);
            this.linkTV = (TextView) itemView.findViewById(R.id.linkTv);
            this.uploadCv = (MaterialCardView) itemView.findViewById(R.id.uploadCv);
            this.downloadCv = (MaterialCardView) itemView.findViewById(R.id.downloadCv);
            this.deleteCv = (MaterialCardView) itemView.findViewById(R.id.deleteCv);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0129  */
        /* JADX WARN: Code duplicated, block: B:61:0x0173  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r5v5, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r5v8 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            String subject;
            ?? r5;
            boolean z;
            boolean z2;
            String strSubstringAfterLast$default;
            String strSubstringAfterLast$default2;
            super.onBind(position);
            try {
                Object obj = this.this$0.filteredAssignments.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "filteredAssignments[position]");
                final Assignment assignment = (Assignment) obj;
                final Context context = this.itemView.getContext();
                TextView textView = this.sub;
                boolean z3 = true;
                String str = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) assignment.getSubject(), new String[]{HelpFormatter.DEFAULT_OPT_PREFIX}, false, 0, 6, (Object) null), 1);
                if (str == null || (subject = StringsKt.trim((CharSequence) str).toString()) == null) {
                    subject = assignment.getSubject();
                }
                textView.setText(subject);
                this.title.setText(assignment.getTitle());
                this.issueDate.setText("Issued: " + this.this$0.orShort(assignment.getIssueDate(), HelpFormatter.DEFAULT_LONG_OPT_PREFIX));
                this.lastDate.setText("Due: " + this.this$0.orShort(assignment.getLastDate(), HelpFormatter.DEFAULT_LONG_OPT_PREFIX));
                String link = assignment.getLink();
                if (!(link == null || StringsKt.isBlank(link))) {
                    this.linkTV.setText(assignment.getLink());
                    r5 = 0;
                    this.linkTV.setVisibility(0);
                    this.linkTV.setTextColor(Color.parseColor("#1976D2"));
                    this.linkTV.getPaint().setUnderlineText(true);
                } else {
                    r5 = 0;
                    this.linkTV.setVisibility(8);
                }
                this.linkTV.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.evaluation.EvaluationAssignmentAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EvaluationAssignmentAdapter.ViewHolder.onBind$lambda$0(assignment, context, view);
                    }
                });
                this.details.setText(assignment.getDetails());
                if (StringsKt.contains((CharSequence) this.this$0.getPreference().getBaseUrl(), (CharSequence) "cempunnapra", true)) {
                    String link2 = assignment.getLink();
                    if (link2 == null || StringsKt.isBlank(link2)) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                boolean z4 = assignment.getUpload() && !z;
                if (assignment.getDetails().length() > 0) {
                    z2 = true;
                } else {
                    String url = assignment.getUrl();
                    if (!(url == null || url.length() == 0) || z4) {
                        z2 = true;
                    } else {
                        String link3 = assignment.getLink();
                        if (link3 == null || link3.length() == 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    }
                }
                if (!z2) {
                    this.detailTV.setVisibility(8);
                    this.detailsLayout.setVisibility(8);
                } else {
                    this.detailTV.setVisibility(r5);
                    this.detailsLayout.setVisibility(assignment.getDetails().length() == 0 ? 8 : 0);
                }
                this.details.setAnimationDuration(250L);
                this.details.setInterpolator(new AccelerateDecelerateInterpolator());
                this.toggle.setBackgroundResource(R.drawable.ic_expand);
                this.details.setExpandInterpolator(new AccelerateDecelerateInterpolator());
                this.details.setCollapseInterpolator(new AccelerateDecelerateInterpolator());
                this.toggle.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.evaluation.EvaluationAssignmentAdapter$ViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EvaluationAssignmentAdapter.ViewHolder.onBind$lambda$1(this.f$0, view);
                    }
                });
                this.detailTV.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.evaluation.EvaluationAssignmentAdapter$ViewHolder$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EvaluationAssignmentAdapter.ViewHolder.onBind$lambda$2(this.f$0, view);
                    }
                });
                this.assDetailsLayout.setVisibility(8);
                this.detailTV.setRotation(90.0f);
                this.isExpanded = r5;
                if (Intrinsics.areEqual(assignment.getStatus(), "SUBMITTED")) {
                    this.submittedView.setBackgroundColor(Color.parseColor("#4CAF50"));
                } else {
                    this.submittedView.setBackgroundColor(Color.parseColor("#F44336"));
                }
                if (Intrinsics.areEqual(assignment.getStatus(), "SUBMITTED") && assignment.getCanSubmit()) {
                    this.deleteBtn.setVisibility(r5);
                    this.deleteCv.setVisibility(r5);
                } else {
                    this.deleteBtn.setVisibility(8);
                    this.deleteCv.setVisibility(8);
                }
                TextView textView2 = this.deleteBtn;
                final EvaluationAssignmentAdapter evaluationAssignmentAdapter = this.this$0;
                textView2.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.evaluation.EvaluationAssignmentAdapter$ViewHolder$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EvaluationAssignmentAdapter.ViewHolder.onBind$lambda$3(evaluationAssignmentAdapter, assignment, view);
                    }
                });
                Regex regex = new Regex("[^A-Za-z0-9.]");
                String url2 = assignment.getUrl();
                if (url2 == null || (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(url2, RemoteSettings.FORWARD_SLASH_STRING, (String) null, 2, (Object) null)) == null) {
                    strSubstringAfterLast$default = "";
                }
                String strReplace = regex.replace(strSubstringAfterLast$default, "");
                String uploadedFile = assignment.getUploadedFile();
                if (uploadedFile == null || (strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(uploadedFile, RemoteSettings.FORWARD_SLASH_STRING, (String) null, 2, (Object) null)) == null) {
                    strSubstringAfterLast$default2 = "";
                }
                String strReplace2 = regex.replace(strSubstringAfterLast$default2, "");
                String url3 = assignment.getUrl();
                if (url3 == null || url3.length() == 0) {
                    this.downBtn.setVisibility(8);
                    this.downloadCv.setVisibility(8);
                } else {
                    this.downBtn.setVisibility(r5);
                    this.downloadCv.setVisibility(r5);
                    TextView textView3 = this.downBtn;
                    AssignmentListener assignmentListener = this.this$0.listener;
                    textView3.setText(assignmentListener != null && assignmentListener.checkFileExistence(strReplace, true) ? "Open" : "Download");
                }
                TextView textView4 = this.downBtn;
                final EvaluationAssignmentAdapter evaluationAssignmentAdapter2 = this.this$0;
                textView4.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.evaluation.EvaluationAssignmentAdapter$ViewHolder$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EvaluationAssignmentAdapter.ViewHolder.onBind$lambda$4(assignment, evaluationAssignmentAdapter2, position, this, view);
                    }
                });
                if (z4) {
                    this.upBtn.setVisibility(r5);
                    this.uploadCv.setVisibility(r5);
                    if (Intrinsics.areEqual(assignment.getStatus(), "SUBMITTED")) {
                        String uploadedFile2 = assignment.getUploadedFile();
                        if (!(uploadedFile2 == null || uploadedFile2.length() == 0)) {
                            AssignmentListener assignmentListener2 = this.this$0.listener;
                            if (assignmentListener2 == 0 || !assignmentListener2.checkFileExistence(strReplace2, r5)) {
                                z3 = false;
                            }
                            if (z3) {
                                this.upBtn.setText("Open File");
                            } else {
                                this.upBtn.setText("View File");
                            }
                            this.uploadCv.setCardBackgroundColor(ContextCompat.getColor(context, R.color.colorPrimary));
                        } else {
                            this.upBtn.setVisibility(8);
                            this.uploadCv.setVisibility(8);
                        }
                    } else {
                        this.upBtn.setText("Upload");
                        this.uploadCv.setCardBackgroundColor(ContextCompat.getColor(context, R.color.colorPrimary));
                    }
                } else {
                    this.upBtn.setVisibility(8);
                    this.uploadCv.setVisibility(8);
                }
                TextView textView5 = this.upBtn;
                final EvaluationAssignmentAdapter evaluationAssignmentAdapter3 = this.this$0;
                textView5.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.evaluation.EvaluationAssignmentAdapter$ViewHolder$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EvaluationAssignmentAdapter.ViewHolder.onBind$lambda$5(assignment, evaluationAssignmentAdapter3, this, position, view);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(Assignment assignment, Context context, View view) {
            String string;
            Intrinsics.checkNotNullParameter(assignment, "$assignment");
            try {
                String link = assignment.getLink();
                if (link == null || (string = StringsKt.trim((CharSequence) link).toString()) == null) {
                    string = "";
                }
                if (string.length() > 0) {
                    if (!StringsKt.startsWith$default(string, "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(string, "https://", false, 2, (Object) null)) {
                        string = "https://" + string;
                    }
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string)));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$1(ViewHolder this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.details.toggle();
            this$0.toggle.setBackgroundResource(this$0.details.isExpanded() ? R.drawable.ic_collapse : R.drawable.ic_expand);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$2(ViewHolder this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            boolean z = !this$0.isExpanded;
            this$0.isExpanded = z;
            this$0.assDetailsLayout.setVisibility(z ? 0 : 8);
            this$0.detailTV.setRotation(this$0.isExpanded ? 270.0f : 90.0f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$3(EvaluationAssignmentAdapter this$0, Assignment assignment, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(assignment, "$assignment");
            AssignmentListener assignmentListener = this$0.listener;
            if (assignmentListener != null) {
                assignmentListener.deleteAssignment(assignment.getId());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$4(Assignment assignment, EvaluationAssignmentAdapter this$0, int i, ViewHolder this$1, View view) {
            Intrinsics.checkNotNullParameter(assignment, "$assignment");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (assignment.getCanDownload()) {
                AssignmentListener assignmentListener = this$0.listener;
                if (assignmentListener != null) {
                    String url = assignment.getUrl();
                    if (url == null) {
                        url = "";
                    }
                    assignmentListener.downloadFile(url, i, true);
                    return;
                }
                return;
            }
            TextView downBtn = this$1.downBtn;
            Intrinsics.checkNotNullExpressionValue(downBtn, "downBtn");
            ToastExtKt.showInfoToast(downBtn, "Question can download only after Start time");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$5(Assignment assignment, EvaluationAssignmentAdapter this$0, ViewHolder this$1, int i, View view) {
            Intrinsics.checkNotNullParameter(assignment, "$assignment");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (!Intrinsics.areEqual(assignment.getStatus(), "NOT SUBMITTED")) {
                AssignmentListener assignmentListener = this$0.listener;
                if (assignmentListener != null) {
                    String uploadedFile = assignment.getUploadedFile();
                    if (uploadedFile == null) {
                        uploadedFile = "";
                    }
                    assignmentListener.downloadFile(uploadedFile, i, false);
                    return;
                }
                return;
            }
            if (assignment.getCanSubmit()) {
                AssignmentListener assignmentListener2 = this$0.listener;
                if (assignmentListener2 != null) {
                    assignmentListener2.onPickDoc(assignment.getId());
                    return;
                }
                return;
            }
            TextView upBtn = this$1.upBtn;
            Intrinsics.checkNotNullExpressionValue(upBtn, "upBtn");
            ToastExtKt.showInfoToast(upBtn, "Student can submit assignment from issued time to the end time.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.setIsRecyclable(false);
        holder.onBind(position);
    }

    public final void addItems(ArrayList<Assignment> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.assignments.clear();
        ArrayList<Assignment> arrayList = list;
        this.assignments.addAll(arrayList);
        this.filteredAssignments.clear();
        this.filteredAssignments.addAll(arrayList);
        notifyDataSetChanged();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x008c  */
    public final void filter(String query) {
        boolean z;
        Intrinsics.checkNotNullParameter(query, "query");
        this.filteredAssignments.clear();
        if (StringsKt.isBlank(query)) {
            this.filteredAssignments.addAll(this.assignments);
        } else {
            String lowerCase = query.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            ArrayList<Assignment> arrayList = this.filteredAssignments;
            ArrayList<Assignment> arrayList2 = this.assignments;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                Assignment assignment = (Assignment) obj;
                String lowerCase2 = assignment.getSubject().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                String str = lowerCase;
                if (!StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) str, false, 2, (Object) null)) {
                    String lowerCase3 = assignment.getTitle().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (!StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str, false, 2, (Object) null)) {
                        String lowerCase4 = assignment.getDetails().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                        z = StringsKt.contains$default((CharSequence) lowerCase4, (CharSequence) str, false, 2, (Object) null);
                    }
                }
                if (z) {
                    arrayList3.add(obj);
                }
            }
            arrayList.addAll(arrayList3);
        }
        notifyDataSetChanged();
    }

    public final void notifyDataChanged(int position) {
        notifyItemChanged(position);
    }

    public final void setAssignmentListener(EvaluationFragment context) {
        this.listener = context;
    }

    public static /* synthetic */ String orShort$default(EvaluationAssignmentAdapter evaluationAssignmentAdapter, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = HelpFormatter.DEFAULT_LONG_OPT_PREFIX;
        }
        return evaluationAssignmentAdapter.orShort(str, str2);
    }

    public final String orShort(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "default");
        String str3 = str;
        return ((str3 == null || StringsKt.isBlank(str3)) || Intrinsics.areEqual(str, "null")) ? str2 : str;
    }
}