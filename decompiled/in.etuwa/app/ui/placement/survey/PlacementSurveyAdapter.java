package in.etuwa.app.ui.placement.survey;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.button.MaterialButton;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.placementsurvey.PlacementSurveyItem;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import in.etuwa.app.ui.leave.duty.fullday.FullDayDialogKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PlacementSurveyAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PlacementSurveyAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private boolean isAscending;
    private PlacementSurveyCallBack listener;
    private final ArrayList<PlacementSurveyItem> surveyList = new ArrayList<>();
    private final ArrayList<PlacementSurveyItem> fullList = new ArrayList<>();
    private String currentFilter = "pending";
    private String currentQuery = "";

    /* JADX INFO: compiled from: PlacementSurveyAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lin/etuwa/app/ui/placement/survey/PlacementSurveyAdapter$PlacementSurveyCallBack;", "", "doPlacementSurvey", "", "trainingId", "", "surveyId", "trainingName", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface PlacementSurveyCallBack {
        void doPlacementSurvey(String trainingId, String surveyId, String trainingName);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_placement_survey, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context)\n   …nt_survey, parent, false)");
            return new ViewHolder(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …mpty_view, parent, false)");
        return new EmptyViewHolder(viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (!this.surveyList.isEmpty()) {
            return this.surveyList.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.surveyList.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: PlacementSurveyAdapter.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J(\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0002J?\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002¢\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\u000fH\u0014J\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u001dH\u0016R\u0016\u0010\u0005\u001a\n \u0006*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0006*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0006*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0006*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0006*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lin/etuwa/app/ui/placement/survey/PlacementSurveyAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/placement/survey/PlacementSurveyAdapter;Landroid/view/View;)V", "accentBar", "kotlin.jvm.PlatformType", "statusBadge", "Landroid/widget/TextView;", "surveyDate", "surveyDoBtn", "Lcom/google/android/material/button/MaterialButton;", "surveyName", "surveyQuestionsCount", "applyAccent", "", SvgConstants.Tags.VIEW, "hex", "", "applyBadge", "badge", "text", "bgHex", "textHex", "applyButton", FullDayDialogKt.ARG_BTN, "btnBg", "btnText", "iconRes", "", CommonCssConstants.ENABLED, "", "(Lcom/google/android/material/button/MaterialButton;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)V", "clear", "onBind", CommonCssConstants.POSITION, "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final View accentBar;
        private final TextView statusBadge;
        private final TextView surveyDate;
        private final MaterialButton surveyDoBtn;
        private final TextView surveyName;
        private final TextView surveyQuestionsCount;
        final /* synthetic */ PlacementSurveyAdapter this$0;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(PlacementSurveyAdapter placementSurveyAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = placementSurveyAdapter;
            this.surveyName = (TextView) itemView.findViewById(R.id.survey_name);
            this.surveyDate = (TextView) itemView.findViewById(R.id.survey_date);
            this.surveyQuestionsCount = (TextView) itemView.findViewById(R.id.survey_questions_count);
            this.statusBadge = (TextView) itemView.findViewById(R.id.survey_status_badge);
            this.accentBar = itemView.findViewById(R.id.view_accent_bar);
            this.surveyDoBtn = (MaterialButton) itemView.findViewById(R.id.survey_do);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0073 A[Catch: Exception -> 0x0131, TryCatch #0 {Exception -> 0x0131, blocks: (B:3:0x0003, B:5:0x001c, B:7:0x0022, B:11:0x002e, B:15:0x0036, B:20:0x0048, B:25:0x0056, B:27:0x005c, B:35:0x0088, B:37:0x0091, B:38:0x0095, B:41:0x009b, B:43:0x00b0, B:46:0x00c7, B:47:0x00f6, B:42:0x009e, B:28:0x0073, B:33:0x0081, B:34:0x0084), top: B:52:0x0003 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x007c  */
        /* JADX WARN: Code duplicated, block: B:31:0x007e  */
        /* JADX WARN: Code duplicated, block: B:33:0x0081 A[Catch: Exception -> 0x0131, TryCatch #0 {Exception -> 0x0131, blocks: (B:3:0x0003, B:5:0x001c, B:7:0x0022, B:11:0x002e, B:15:0x0036, B:20:0x0048, B:25:0x0056, B:27:0x005c, B:35:0x0088, B:37:0x0091, B:38:0x0095, B:41:0x009b, B:43:0x00b0, B:46:0x00c7, B:47:0x00f6, B:42:0x009e, B:28:0x0073, B:33:0x0081, B:34:0x0084), top: B:52:0x0003 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x0084 A[Catch: Exception -> 0x0131, TryCatch #0 {Exception -> 0x0131, blocks: (B:3:0x0003, B:5:0x001c, B:7:0x0022, B:11:0x002e, B:15:0x0036, B:20:0x0048, B:25:0x0056, B:27:0x005c, B:35:0x0088, B:37:0x0091, B:38:0x0095, B:41:0x009b, B:43:0x00b0, B:46:0x00c7, B:47:0x00f6, B:42:0x009e, B:28:0x0073, B:33:0x0081, B:34:0x0084), top: B:52:0x0003 }] */
        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(int position) {
            boolean z;
            String str;
            String str2;
            super.onBind(position);
            try {
                Object obj = this.this$0.surveyList.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "surveyList[position]");
                final PlacementSurveyItem placementSurveyItem = (PlacementSurveyItem) obj;
                TextView textView = this.surveyName;
                String trainingName = placementSurveyItem.getTrainingName();
                if (trainingName == null) {
                    trainingName = "Training Feedback";
                }
                textView.setText(trainingName);
                String trainingDate = placementSurveyItem.getTrainingDate();
                String str3 = "";
                if (trainingDate == null) {
                    trainingDate = "";
                }
                String trainingEndDate = placementSurveyItem.getTrainingEndDate();
                if (trainingEndDate != null) {
                    str3 = trainingEndDate;
                }
                TextView textView2 = this.surveyDate;
                if (trainingDate.length() > 0) {
                    if (!(str3.length() > 0) || Intrinsics.areEqual(trainingDate, str3)) {
                        if (trainingDate.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            str = trainingDate;
                        }
                    } else {
                        str = trainingDate + " - " + str3;
                    }
                } else {
                    if (trainingDate.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = trainingDate;
                    }
                }
                textView2.setText(str);
                Integer questionCount = placementSurveyItem.getQuestionCount();
                int iIntValue = questionCount != null ? questionCount.intValue() : 0;
                TextView textView3 = this.surveyQuestionsCount;
                if (iIntValue == 1) {
                    str2 = "1 Question";
                } else {
                    str2 = iIntValue + " Questions";
                }
                textView3.setText(str2);
                if (Intrinsics.areEqual((Object) placementSurveyItem.isSubmitted(), (Object) true)) {
                    View accentBar = this.accentBar;
                    Intrinsics.checkNotNullExpressionValue(accentBar, "accentBar");
                    applyAccent(accentBar, "#1D9E75");
                    TextView statusBadge = this.statusBadge;
                    Intrinsics.checkNotNullExpressionValue(statusBadge, "statusBadge");
                    applyBadge(statusBadge, "Completed", "#E8F5E9", "#1B5E20");
                    MaterialButton surveyDoBtn = this.surveyDoBtn;
                    Intrinsics.checkNotNullExpressionValue(surveyDoBtn, "surveyDoBtn");
                    applyButton(surveyDoBtn, "Completed", "#E8F5E9", "#1B5E20", Integer.valueOf(R.drawable.ic_check), false);
                    return;
                }
                View accentBar2 = this.accentBar;
                Intrinsics.checkNotNullExpressionValue(accentBar2, "accentBar");
                applyAccent(accentBar2, "#545996");
                TextView statusBadge2 = this.statusBadge;
                Intrinsics.checkNotNullExpressionValue(statusBadge2, "statusBadge");
                applyBadge(statusBadge2, "Pending", "#FAEEDA", "#854F0B");
                MaterialButton surveyDoBtn2 = this.surveyDoBtn;
                Intrinsics.checkNotNullExpressionValue(surveyDoBtn2, "surveyDoBtn");
                applyButton(surveyDoBtn2, "Take Survey", "#545996", "#FFFFFF", Integer.valueOf(R.drawable.ic_survey_check), true);
                MaterialButton materialButton = this.surveyDoBtn;
                final PlacementSurveyAdapter placementSurveyAdapter = this.this$0;
                materialButton.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PlacementSurveyAdapter.ViewHolder.onBind$lambda$0(placementSurveyAdapter, placementSurveyItem, view);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(PlacementSurveyAdapter this$0, PlacementSurveyItem item, View view) {
            String string;
            String string2;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(item, "$item");
            PlacementSurveyCallBack placementSurveyCallBack = this$0.listener;
            if (placementSurveyCallBack != null) {
                Integer trainingId = item.getTrainingId();
                if (trainingId == null || (string = trainingId.toString()) == null) {
                    string = "";
                }
                Integer surveyId = item.getSurveyId();
                if (surveyId == null || (string2 = surveyId.toString()) == null) {
                    string2 = "";
                }
                String trainingName = item.getTrainingName();
                placementSurveyCallBack.doPlacementSurvey(string, string2, trainingName != null ? trainingName : "");
            }
        }

        private final void applyAccent(View view, String hex) {
            view.setBackgroundColor(Color.parseColor(hex));
        }

        private final void applyBadge(TextView badge, String text, String bgHex, String textHex) {
            badge.setText(text);
            badge.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(bgHex)));
            badge.setTextColor(Color.parseColor(textHex));
        }

        private final void applyButton(MaterialButton btn, String text, String btnBg, String btnText, Integer iconRes, boolean enabled) {
            btn.setText(text);
            btn.setEnabled(enabled);
            btn.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(btnBg)));
            btn.setTextColor(Color.parseColor(btnText));
            btn.setIcon(iconRes != null ? ContextCompat.getDrawable(btn.getContext(), iconRes.intValue()) : null);
            btn.setIconTint(ColorStateList.valueOf(Color.parseColor(btnText)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void addItems(ArrayList<PlacementSurveyItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.surveyList.clear();
        ArrayList<PlacementSurveyItem> arrayList = list;
        this.surveyList.addAll(arrayList);
        this.fullList.clear();
        this.fullList.addAll(arrayList);
        applyCombinedFilter$default(this, null, 1, null);
    }

    public final void setFilter(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.currentFilter = type;
        applyCombinedFilter$default(this, null, 1, null);
    }

    public static /* synthetic */ void applyCombinedFilter$default(PlacementSurveyAdapter placementSurveyAdapter, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = placementSurveyAdapter.currentQuery;
        }
        placementSurveyAdapter.applyCombinedFilter(str);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    public final void applyCombinedFilter(String query) {
        List listSortedWith;
        Intrinsics.checkNotNullParameter(query, "query");
        this.currentQuery = query;
        ArrayList<PlacementSurveyItem> arrayList = this.fullList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            PlacementSurveyItem placementSurveyItem = (PlacementSurveyItem) obj;
            boolean z = true;
            boolean zAreEqual = Intrinsics.areEqual((Object) placementSurveyItem.isSubmitted(), (Object) true);
            String str = this.currentFilter;
            if (!Intrinsics.areEqual(str, "completed")) {
                zAreEqual = (Intrinsics.areEqual(str, "pending") && zAreEqual) ? false : true;
            }
            String trainingName = placementSurveyItem.getTrainingName();
            boolean z2 = trainingName != null && StringsKt.contains((CharSequence) trainingName, (CharSequence) this.currentQuery, true);
            if (!zAreEqual) {
                z = false;
            } else if (!(this.currentQuery.length() == 0) && !z2) {
                z = false;
            }
            if (z) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        final SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        if (this.isAscending) {
            listSortedWith = CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyAdapter$applyCombinedFilter$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    String trainingDate;
                    Date date = null;
                    try {
                        trainingDate = ((PlacementSurveyItem) t).getTrainingDate();
                    } catch (Exception unused) {
                    }
                    Date date2 = trainingDate != null ? simpleDateFormat.parse(trainingDate) : null;
                    try {
                        String trainingDate2 = ((PlacementSurveyItem) t2).getTrainingDate();
                        if (trainingDate2 != null) {
                            date = simpleDateFormat.parse(trainingDate2);
                        }
                    } catch (Exception unused2) {
                    }
                    return ComparisonsKt.compareValues(date2, date);
                }
            });
        } else {
            listSortedWith = CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyAdapter$applyCombinedFilter$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    String trainingDate;
                    Date date = null;
                    try {
                        trainingDate = ((PlacementSurveyItem) t2).getTrainingDate();
                    } catch (Exception unused) {
                    }
                    Date date2 = trainingDate != null ? simpleDateFormat.parse(trainingDate) : null;
                    try {
                        String trainingDate2 = ((PlacementSurveyItem) t).getTrainingDate();
                        if (trainingDate2 != null) {
                            date = simpleDateFormat.parse(trainingDate2);
                        }
                    } catch (Exception unused2) {
                    }
                    return ComparisonsKt.compareValues(date2, date);
                }
            });
        }
        this.surveyList.clear();
        this.surveyList.addAll(listSortedWith);
        notifyDataSetChanged();
    }

    public final void toggleSort() {
        this.isAscending = !this.isAscending;
        applyCombinedFilter$default(this, null, 1, null);
    }

    public final void setPlacementSurveyCallBack(PlacementSurveyCallBack callback) {
        this.listener = callback;
    }
}