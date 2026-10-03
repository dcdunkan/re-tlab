package in.etuwa.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import in.etuwa.app.R;

/* JADX INFO: loaded from: classes3.dex */
public final class RowPlacementSurveyBinding implements ViewBinding {
    public final MaterialCardView cardPlacementSurvey;
    private final MaterialCardView rootView;
    public final TextView surveyDate;
    public final MaterialButton surveyDo;
    public final TextView surveyName;
    public final TextView surveyQuestionsCount;
    public final TextView surveyStatusBadge;
    public final View viewAccentBar;

    private RowPlacementSurveyBinding(MaterialCardView rootView, MaterialCardView cardPlacementSurvey, TextView surveyDate, MaterialButton surveyDo, TextView surveyName, TextView surveyQuestionsCount, TextView surveyStatusBadge, View viewAccentBar) {
        this.rootView = rootView;
        this.cardPlacementSurvey = cardPlacementSurvey;
        this.surveyDate = surveyDate;
        this.surveyDo = surveyDo;
        this.surveyName = surveyName;
        this.surveyQuestionsCount = surveyQuestionsCount;
        this.surveyStatusBadge = surveyStatusBadge;
        this.viewAccentBar = viewAccentBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static RowPlacementSurveyBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static RowPlacementSurveyBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.row_placement_survey, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static RowPlacementSurveyBinding bind(View rootView) {
        View viewFindChildViewById;
        MaterialCardView materialCardView = (MaterialCardView) rootView;
        int i = R.id.survey_date;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.survey_do;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton != null) {
                i = R.id.survey_name;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.survey_questions_count;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.survey_status_badge;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.view_accent_bar))) != null) {
                            return new RowPlacementSurveyBinding(materialCardView, materialCardView, textView, materialButton, textView2, textView3, textView4, viewFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}