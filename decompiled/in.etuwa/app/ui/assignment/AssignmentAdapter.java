package in.etuwa.app.ui.assignment;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import at.blogc.android.views.ExpandableTextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.card.MaterialCardView;
import com.google.firebase.crashlytics.buildtools.reloc.org.apache.commons.cli.HelpFormatter;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.assignment.Assignment;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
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

/* JADX INFO: compiled from: AssignmentAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class AssignmentAdapter extends RecyclerView.Adapter<BaseViewHolder> implements KoinComponent {
    private final ArrayList<Assignment> assignments;
    private Boolean flag;
    private AssignmentListener listener;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;

    /* JADX INFO: compiled from: AssignmentAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H&J \u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H&¨\u0006\u000f"}, d2 = {"Lin/etuwa/app/ui/assignment/AssignmentAdapter$AssignmentListener;", "", "checkFileExistence", "", "fileName", "", "flag", "deleteAssignment", "", "id", "downloadFile", "url", CommonCssConstants.POSITION, "", "onPickDoc", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface AssignmentListener {
        boolean checkFileExistence(String fileName, boolean flag);

        void deleteAssignment(String id);

        void downloadFile(String url, int position, boolean flag);

        void onPickDoc(String id);
    }

    public AssignmentAdapter() {
        final AssignmentAdapter assignmentAdapter = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.assignment.AssignmentAdapter$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = assignmentAdapter;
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
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_assignment, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …ssignment, parent, false)");
            return new ViewHolder(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "from(parent.context).inf…  false\n                )");
        return new EmptyViewHolder(viewInflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.assignments.size() > 0) {
            return this.assignments.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.assignments.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: AssignmentAdapter.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001c\u001a\u00020\u001dH\u0014J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0007*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u0007*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n \u0007*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lin/etuwa/app/ui/assignment/AssignmentAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/assignment/AssignmentAdapter;Landroid/view/View;)V", "assDetailsLayout", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "assExpandLayout", "deleteBtn", "Landroid/widget/TextView;", "deleteCv", "Lcom/google/android/material/card/MaterialCardView;", "detailTV", ErrorBundle.DETAIL_ENTRY, "Lat/blogc/android/views/ExpandableTextView;", "detailsLayout", "downBtn", "downloadCv", "issueDate", "lastDate", "linkTV", "sub", "submittedView", "title", "toggle", "upBtn", "uploadCv", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final LinearLayout assDetailsLayout;
        private final LinearLayout assExpandLayout;
        private final TextView deleteBtn;
        private final MaterialCardView deleteCv;
        private final TextView detailTV;
        private final ExpandableTextView details;
        private final LinearLayout detailsLayout;
        private final TextView downBtn;
        private final MaterialCardView downloadCv;
        private final TextView issueDate;
        private final TextView lastDate;
        private final TextView linkTV;
        private final TextView sub;
        private final View submittedView;
        final /* synthetic */ AssignmentAdapter this$0;
        private final TextView title;
        private final TextView toggle;
        private final TextView upBtn;
        private final MaterialCardView uploadCv;

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$5(View view) {
        }

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(AssignmentAdapter assignmentAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = assignmentAdapter;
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
            this.assExpandLayout = (LinearLayout) itemView.findViewById(R.id.expand_ass_layout);
            this.submittedView = itemView.findViewById(R.id.submitted_view);
            this.detailTV = (TextView) itemView.findViewById(R.id.details);
            this.linkTV = (TextView) itemView.findViewById(R.id.linkTv);
            this.uploadCv = (MaterialCardView) itemView.findViewById(R.id.uploadCv);
            this.downloadCv = (MaterialCardView) itemView.findViewById(R.id.downloadCv);
            this.deleteCv = (MaterialCardView) itemView.findViewById(R.id.deleteCv);
        }

        /* JADX WARN: Code duplicated, block: B:75:0x0236  */
        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            String strSubstringAfterLast$default;
            String strSubstringAfterLast$default2;
            boolean z;
            super.onBind(position);
            try {
                Object obj = this.this$0.assignments.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "assignments[position]");
                final Assignment assignment = (Assignment) obj;
                boolean z2 = true;
                this.sub.setText(StringsKt.trim((CharSequence) StringsKt.split$default((CharSequence) assignment.getSubject(), new String[]{HelpFormatter.DEFAULT_OPT_PREFIX}, false, 0, 6, (Object) null).get(1)).toString());
                this.title.setText(assignment.getTitle());
                this.issueDate.setText(assignment.getIssueDate());
                this.lastDate.setText(assignment.getLastDate());
                String link = assignment.getLink();
                if (!(link == null || StringsKt.isBlank(link))) {
                    this.linkTV.setText(assignment.getLink());
                    this.linkTV.setVisibility(0);
                    this.linkTV.setTextColor(Color.parseColor("#1976D2"));
                    this.linkTV.getPaint().setUnderlineText(true);
                } else {
                    this.linkTV.setVisibility(8);
                }
                this.linkTV.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.assignment.AssignmentAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AssignmentAdapter.ViewHolder.onBind$lambda$0(assignment, this, view);
                    }
                });
                this.details.setText(assignment.getDetails());
                if (Intrinsics.areEqual(assignment.getDetails(), "")) {
                    this.detailTV.setVisibility(8);
                } else {
                    this.detailTV.setVisibility(0);
                }
                this.detailsLayout.setVisibility(assignment.getDetails().length() == 0 ? 8 : 0);
                this.details.setAnimationDuration(1500L);
                this.details.setInterpolator(new OvershootInterpolator());
                this.toggle.setBackgroundResource(R.drawable.ic_expand);
                this.details.setExpandInterpolator(new OvershootInterpolator());
                this.details.setCollapseInterpolator(new OvershootInterpolator());
                this.toggle.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.assignment.AssignmentAdapter$ViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AssignmentAdapter.ViewHolder.onBind$lambda$1(this.f$0, view);
                    }
                });
                if (Intrinsics.areEqual(assignment.getStatus(), "SUBMITTED")) {
                    this.submittedView.setBackgroundColor(Color.rgb(120, 217, 3));
                } else {
                    this.submittedView.setBackgroundColor(Color.rgb(225, 51, 0));
                }
                if (Intrinsics.areEqual(assignment.getStatus(), "SUBMITTED") && assignment.getCanSubmit()) {
                    this.deleteBtn.setVisibility(0);
                    this.deleteCv.setVisibility(0);
                } else {
                    this.deleteBtn.setVisibility(8);
                    this.deleteCv.setVisibility(8);
                }
                TextView textView = this.deleteBtn;
                final AssignmentAdapter assignmentAdapter = this.this$0;
                textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.assignment.AssignmentAdapter$ViewHolder$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AssignmentAdapter.ViewHolder.onBind$lambda$2(assignmentAdapter, assignment, view);
                    }
                });
                Regex regex = new Regex("[^A-Za-z0-9.]");
                String url = assignment.getUrl();
                if (url == null || (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(url, RemoteSettings.FORWARD_SLASH_STRING, (String) null, 2, (Object) null)) == null) {
                    strSubstringAfterLast$default = "";
                }
                String strReplace = regex.replace(strSubstringAfterLast$default, "");
                String uploadedFile = assignment.getUploadedFile();
                if (uploadedFile == null || (strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(uploadedFile, RemoteSettings.FORWARD_SLASH_STRING, (String) null, 2, (Object) null)) == null) {
                    strSubstringAfterLast$default2 = "";
                }
                String strReplace2 = regex.replace(strSubstringAfterLast$default2, "");
                String url2 = assignment.getUrl();
                if (url2 == null || url2.length() == 0) {
                    this.downBtn.setVisibility(8);
                    this.downloadCv.setVisibility(8);
                } else {
                    this.downBtn.setVisibility(0);
                    this.downloadCv.setVisibility(0);
                    AssignmentListener assignmentListener = this.this$0.listener;
                    if (assignmentListener != null && assignmentListener.checkFileExistence(strReplace, true)) {
                        this.downBtn.setText("Open");
                    } else {
                        this.downBtn.setText("Download");
                    }
                }
                TextView textView2 = this.downBtn;
                final AssignmentAdapter assignmentAdapter2 = this.this$0;
                textView2.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.assignment.AssignmentAdapter$ViewHolder$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AssignmentAdapter.ViewHolder.onBind$lambda$3(assignment, assignmentAdapter2, position, this, view);
                    }
                });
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
                if (assignment.getUpload() && !z) {
                    this.upBtn.setVisibility(0);
                    this.uploadCv.setVisibility(0);
                    if (Intrinsics.areEqual(assignment.getStatus(), "SUBMITTED")) {
                        String uploadedFile2 = assignment.getUploadedFile();
                        if (!(uploadedFile2 == null || uploadedFile2.length() == 0)) {
                            AssignmentListener assignmentListener2 = this.this$0.listener;
                            if (assignmentListener2 == null || !assignmentListener2.checkFileExistence(strReplace2, false)) {
                                z2 = false;
                            }
                            if (z2) {
                                this.upBtn.setText("Open Submitted File");
                                this.upBtn.setBackgroundTintList(ContextCompat.getColorStateList(this.itemView.getContext(), R.color.colorAssignmentOpen));
                            } else {
                                this.upBtn.setText("View Submitted File");
                                this.upBtn.setBackgroundTintList(ContextCompat.getColorStateList(this.itemView.getContext(), R.color.colorAssignmentDownload));
                            }
                        } else {
                            this.upBtn.setVisibility(8);
                            this.uploadCv.setVisibility(8);
                        }
                    } else {
                        this.upBtn.setText("Upload");
                        this.upBtn.setBackgroundTintList(ContextCompat.getColorStateList(this.itemView.getContext(), R.color.colorAssignmentUpload));
                    }
                } else {
                    this.upBtn.setVisibility(8);
                    this.uploadCv.setVisibility(8);
                }
                TextView textView3 = this.upBtn;
                final AssignmentAdapter assignmentAdapter3 = this.this$0;
                textView3.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.assignment.AssignmentAdapter$ViewHolder$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AssignmentAdapter.ViewHolder.onBind$lambda$4(assignment, assignmentAdapter3, this, position, view);
                    }
                });
                this.assExpandLayout.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.assignment.AssignmentAdapter$ViewHolder$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AssignmentAdapter.ViewHolder.onBind$lambda$5(view);
                    }
                });
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(Assignment assignment, ViewHolder this$0, View view) {
            String string;
            Intrinsics.checkNotNullParameter(assignment, "$assignment");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            try {
                String link = assignment.getLink();
                if (link == null || (string = StringsKt.trim((CharSequence) link).toString()) == null) {
                    string = "";
                }
                if (string.length() > 0) {
                    if (!StringsKt.startsWith$default(string, "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(string, "https://", false, 2, (Object) null)) {
                        string = "https://" + string;
                    }
                    this$0.itemView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string)));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$1(ViewHolder this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.details.toggle();
            if (this$0.details.isExpanded()) {
                this$0.details.collapse();
                this$0.toggle.setBackgroundResource(R.drawable.ic_expand);
            } else {
                this$0.details.expand();
                this$0.toggle.setBackgroundResource(R.drawable.ic_collapse);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$2(AssignmentAdapter this$0, Assignment assignment, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(assignment, "$assignment");
            AssignmentListener assignmentListener = this$0.listener;
            if (assignmentListener != null) {
                assignmentListener.deleteAssignment(assignment.getId());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$3(Assignment assignment, AssignmentAdapter this$0, int i, ViewHolder this$1, View view) {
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
        public static final void onBind$lambda$4(Assignment assignment, AssignmentAdapter this$0, ViewHolder this$1, int i, View view) {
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

    public final void addItems(ArrayList<Assignment> list, boolean flag) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.assignments.clear();
        this.assignments.addAll(list);
        this.flag = Boolean.valueOf(flag);
        notifyDataSetChanged();
    }

    public final void notifyDataChanged(int position) {
        notifyItemChanged(position);
    }

    public final void setAssignmentListener(AssignmentFragment context) {
        this.listener = context;
    }
}