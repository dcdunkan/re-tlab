package in.etuwa.app.ui.placement.survey.questions;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.placementsurvey.PlacementFeedbackAnswer;
import in.etuwa.app.data.model.placementsurvey.PlacementQuestion;
import in.etuwa.app.data.model.placementsurvey.PlacementQuestionOption;
import in.etuwa.app.data.model.placementsurvey.PlacementSurveyQuestionsResponse;
import in.etuwa.app.data.model.placementsurvey.SubmitPlacementFeedbackRequest;
import in.etuwa.app.data.model.placementsurvey.SubmitPlacementFeedbackResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.FragmentPlacementSurveyQuestionsBinding;
import in.etuwa.app.helper.MainCallBackListener;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.utils.RecycleExtKt;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: PlacementSurveyQuestionsFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PlacementSurveyQuestionsFragment extends BaseFragment implements PlacementQuestionNumberAdapter.QuestionNumberCallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentPlacementSurveyQuestionsBinding _binding;
    private int currentQuestionIndex;
    private boolean isSettingText;
    private MainCallBackListener listener;

    /* JADX INFO: renamed from: numberAdapter$delegate, reason: from kotlin metadata */
    private final Lazy numberAdapter;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private final ArrayList<PlacementQuestion> questionsList;
    private String surveyId;
    private String trainingId;
    private String trainingName;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: compiled from: PlacementSurveyQuestionsFragment.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Status.values().length];
            try {
                iArr[Status.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Status.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Status.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Status.EXCEPTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final PlacementSurveyQuestionsFragment newInstance(String str, String str2, String str3) {
        return INSTANCE.newInstance(str, str2, str3);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public PlacementSurveyQuestionsFragment() {
        final PlacementSurveyQuestionsFragment placementSurveyQuestionsFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return placementSurveyQuestionsFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(placementSurveyQuestionsFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(placementSurveyQuestionsFragment, Reflection.getOrCreateKotlinClass(PlacementSurveyQuestionsViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsFragment$special$$inlined$viewModel$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function0.invoke()).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(PlacementSurveyQuestionsViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final PlacementSurveyQuestionsFragment placementSurveyQuestionsFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.numberAdapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<PlacementQuestionNumberAdapter>() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.placement.survey.questions.PlacementQuestionNumberAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final PlacementQuestionNumberAdapter invoke() {
                ComponentCallbacks componentCallbacks = placementSurveyQuestionsFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(PlacementQuestionNumberAdapter.class), b2, b3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = placementSurveyQuestionsFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b4, b5);
            }
        });
        this.trainingId = "";
        this.surveyId = "";
        this.trainingName = "";
        this.questionsList = new ArrayList<>();
    }

    private final PlacementSurveyQuestionsViewModel getViewModel() {
        return (PlacementSurveyQuestionsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PlacementQuestionNumberAdapter getNumberAdapter() {
        return (PlacementQuestionNumberAdapter) this.numberAdapter.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final FragmentPlacementSurveyQuestionsBinding get_binding() {
        return this._binding;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    /* JADX INFO: compiled from: PlacementSurveyQuestionsFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¨\u0006\t"}, d2 = {"Lin/etuwa/app/ui/placement/survey/questions/PlacementSurveyQuestionsFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/placement/survey/questions/PlacementSurveyQuestionsFragment;", "trainingId", "", "surveyId", "trainingName", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final PlacementSurveyQuestionsFragment newInstance(String trainingId, String surveyId, String trainingName) {
            Intrinsics.checkNotNullParameter(trainingId, "trainingId");
            Intrinsics.checkNotNullParameter(surveyId, "surveyId");
            Intrinsics.checkNotNullParameter(trainingName, "trainingName");
            PlacementSurveyQuestionsFragment placementSurveyQuestionsFragment = new PlacementSurveyQuestionsFragment();
            Bundle bundle = new Bundle();
            bundle.putString("arg_training_id", trainingId);
            bundle.putString("arg_survey_id", surveyId);
            bundle.putString("arg_training_name", trainingName);
            placementSurveyQuestionsFragment.setArguments(bundle);
            return placementSurveyQuestionsFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("arg_training_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "it.getString(ARG_TRAINING_ID, \"\")");
            this.trainingId = string;
            String string2 = arguments.getString("arg_survey_id", "");
            Intrinsics.checkNotNullExpressionValue(string2, "it.getString(ARG_SURVEY_ID, \"\")");
            this.surveyId = string2;
            String string3 = arguments.getString("arg_training_name", "");
            Intrinsics.checkNotNullExpressionValue(string3, "it.getString(ARG_TRAINING_NAME, \"\")");
            this.trainingName = string3;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentPlacementSurveyQuestionsBinding.inflate(inflater, container, false);
        FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding = get_binding();
        if (fragmentPlacementSurveyQuestionsBinding != null) {
            fragmentPlacementSurveyQuestionsBinding.setPlacementSurveyQuestionsViewModel(getViewModel());
        }
        FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding2 = get_binding();
        if (fragmentPlacementSurveyQuestionsBinding2 != null) {
            fragmentPlacementSurveyQuestionsBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding3 = get_binding();
        if (fragmentPlacementSurveyQuestionsBinding3 != null) {
            return fragmentPlacementSurveyQuestionsBinding3.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setUp();
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void setUp() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle("Placement Survey");
        }
        hideBaseView();
        getPreference().setNewLogin(false);
        FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding = get_binding();
        TextView textView = fragmentPlacementSurveyQuestionsBinding != null ? fragmentPlacementSurveyQuestionsBinding.subTv : null;
        if (textView != null) {
            textView.setText(this.trainingName);
        }
        FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding2 = get_binding();
        RecyclerView recyclerView = fragmentPlacementSurveyQuestionsBinding2 != null ? fragmentPlacementSurveyQuestionsBinding2.rvQuestionNo : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getNumberAdapter());
        }
        getNumberAdapter().setQuestionNumberCallBack(this);
        setupButtons();
        setupDescriptiveTextWatcher();
        listenQuestionsResponse();
        listenSubmitResponse();
        getViewModel().getPlacementSurveyQuestions(this.trainingId);
    }

    private final void setupButtons() {
        MaterialButton materialButton;
        MaterialButton materialButton2;
        MaterialButton materialButton3;
        FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding = get_binding();
        if (fragmentPlacementSurveyQuestionsBinding != null && (materialButton3 = fragmentPlacementSurveyQuestionsBinding.backBtn) != null) {
            materialButton3.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlacementSurveyQuestionsFragment.setupButtons$lambda$1(this.f$0, view);
                }
            });
        }
        FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding2 = get_binding();
        if (fragmentPlacementSurveyQuestionsBinding2 != null && (materialButton2 = fragmentPlacementSurveyQuestionsBinding2.nextBtn) != null) {
            materialButton2.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlacementSurveyQuestionsFragment.setupButtons$lambda$2(this.f$0, view);
                }
            });
        }
        FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding3 = get_binding();
        if (fragmentPlacementSurveyQuestionsBinding3 == null || (materialButton = fragmentPlacementSurveyQuestionsBinding3.finishBtn) == null) {
            return;
        }
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlacementSurveyQuestionsFragment.setupButtons$lambda$3(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtons$lambda$1(PlacementSurveyQuestionsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.saveCurrentAnswer();
        int i = this$0.currentQuestionIndex;
        if (i > 0) {
            int i2 = i - 1;
            this$0.currentQuestionIndex = i2;
            this$0.displayQuestion(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtons$lambda$2(PlacementSurveyQuestionsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.saveCurrentAnswer();
        if (this$0.currentQuestionIndex < this$0.questionsList.size() - 1) {
            int i = this$0.currentQuestionIndex + 1;
            this$0.currentQuestionIndex = i;
            this$0.displayQuestion(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtons$lambda$3(PlacementSurveyQuestionsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.saveCurrentAnswer();
        this$0.confirmAndSubmit();
    }

    private final void setupDescriptiveTextWatcher() {
        TextInputEditText textInputEditText;
        FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding = get_binding();
        if (fragmentPlacementSurveyQuestionsBinding == null || (textInputEditText = fragmentPlacementSurveyQuestionsBinding.etDescriptive) == null) {
            return;
        }
        textInputEditText.addTextChangedListener(new TextWatcher() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsFragment.setupDescriptiveTextWatcher.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String string;
                if (PlacementSurveyQuestionsFragment.this.isSettingText) {
                    return;
                }
                int size = PlacementSurveyQuestionsFragment.this.questionsList.size();
                int i = PlacementSurveyQuestionsFragment.this.currentQuestionIndex;
                boolean z = false;
                if (i >= 0 && i < size) {
                    z = true;
                }
                if (z) {
                    PlacementQuestion placementQuestion = (PlacementQuestion) PlacementSurveyQuestionsFragment.this.questionsList.get(PlacementSurveyQuestionsFragment.this.currentQuestionIndex);
                    if (s == null || (string = s.toString()) == null) {
                        string = "";
                    }
                    placementQuestion.setAnswerText(string);
                    PlacementSurveyQuestionsFragment.this.getNumberAdapter().notifyItemChanged(PlacementSurveyQuestionsFragment.this.currentQuestionIndex);
                }
            }
        });
    }

    private final void saveCurrentAnswer() {
        String string;
        TextInputEditText textInputEditText;
        Editable text;
        int size = this.questionsList.size();
        int i = this.currentQuestionIndex;
        boolean z = false;
        if (i >= 0 && i < size) {
            z = true;
        }
        if (z) {
            PlacementQuestion placementQuestion = this.questionsList.get(i);
            Intrinsics.checkNotNullExpressionValue(placementQuestion, "questionsList[currentQuestionIndex]");
            PlacementQuestion placementQuestion2 = placementQuestion;
            Integer type = placementQuestion2.getType();
            if (type != null && type.intValue() == 1) {
                FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding = get_binding();
                if (fragmentPlacementSurveyQuestionsBinding == null || (textInputEditText = fragmentPlacementSurveyQuestionsBinding.etDescriptive) == null || (text = textInputEditText.getText()) == null || (string = text.toString()) == null) {
                    string = "";
                }
                placementQuestion2.setAnswerText(string);
            }
        }
    }

    private final void listenQuestionsResponse() {
        getViewModel().getQuestionsResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PlacementSurveyQuestionsFragment.listenQuestionsResponse$lambda$6(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenQuestionsResponse$lambda$6(PlacementSurveyQuestionsFragment this$0, Resource resource) {
        View root;
        View root2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i != 1) {
            if (i == 2) {
                this$0.showProgress();
                return;
            }
            if (i == 3) {
                this$0.hideProgress();
                this$0.showBaseView();
                return;
            }
            if (i != 4) {
                return;
            }
            this$0.hideProgress();
            this$0.showBaseView();
            FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding = this$0.get_binding();
            if (fragmentPlacementSurveyQuestionsBinding == null || (root2 = fragmentPlacementSurveyQuestionsBinding.getRoot()) == null) {
                return;
            }
            String message = resource.getMessage();
            if (message == null) {
                message = "Failed to load questions";
            }
            ToastExtKt.showErrorToast(root2, message);
            return;
        }
        this$0.hideProgress();
        PlacementSurveyQuestionsResponse placementSurveyQuestionsResponse = (PlacementSurveyQuestionsResponse) resource.getData();
        if (placementSurveyQuestionsResponse != null) {
            this$0.showBaseView();
            this$0.questionsList.clear();
            ArrayList<PlacementQuestion> questions = placementSurveyQuestionsResponse.getQuestions();
            if (questions != null) {
                this$0.questionsList.addAll(questions);
            }
            if (!this$0.questionsList.isEmpty()) {
                this$0.getNumberAdapter().setItems(this$0.questionsList, 0);
                this$0.currentQuestionIndex = 0;
                this$0.displayQuestion(0);
            } else {
                FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding2 = this$0.get_binding();
                if (fragmentPlacementSurveyQuestionsBinding2 == null || (root = fragmentPlacementSurveyQuestionsBinding2.getRoot()) == null) {
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(root, "root");
                ToastExtKt.showErrorToast(root, "No questions found for this survey.");
            }
        }
    }

    private final void displayQuestion(int index) {
        TextInputEditText textInputEditText;
        TextInputEditText textInputEditText2;
        MaterialButton materialButton;
        RecyclerView recyclerView;
        if (index >= 0 && index < this.questionsList.size()) {
            PlacementQuestion placementQuestion = this.questionsList.get(index);
            Intrinsics.checkNotNullExpressionValue(placementQuestion, "questionsList[index]");
            PlacementQuestion placementQuestion2 = placementQuestion;
            int size = this.questionsList.size();
            FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding = get_binding();
            TextView textView = fragmentPlacementSurveyQuestionsBinding != null ? fragmentPlacementSurveyQuestionsBinding.questionTv : null;
            if (textView != null) {
                textView.setText((index + 1) + " / " + size);
            }
            int i = index + 1;
            int i2 = (int) ((i / size) * 100);
            FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding2 = get_binding();
            ProgressBar progressBar = fragmentPlacementSurveyQuestionsBinding2 != null ? fragmentPlacementSurveyQuestionsBinding2.surveyProgress : null;
            if (progressBar != null) {
                progressBar.setProgress(i2);
            }
            getNumberAdapter().setCurrentIndex(index);
            FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding3 = get_binding();
            if (fragmentPlacementSurveyQuestionsBinding3 != null && (recyclerView = fragmentPlacementSurveyQuestionsBinding3.rvQuestionNo) != null) {
                recyclerView.smoothScrollToPosition(index);
            }
            String typeText = placementQuestion2.getTypeText();
            if (typeText == null) {
                Integer type = placementQuestion2.getType();
                typeText = (type != null && type.intValue() == 2) ? "MCQ" : "Descriptive";
            }
            FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding4 = get_binding();
            TextView textView2 = fragmentPlacementSurveyQuestionsBinding4 != null ? fragmentPlacementSurveyQuestionsBinding4.placementSurveyQuestionNo : null;
            if (textView2 != null) {
                textView2.setText("Question " + i + " (" + typeText + ")");
            }
            FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding5 = get_binding();
            TextView textView3 = fragmentPlacementSurveyQuestionsBinding5 != null ? fragmentPlacementSurveyQuestionsBinding5.placementSurveyQuestion : null;
            if (textView3 != null) {
                String question = placementQuestion2.getQuestion();
                textView3.setText(question != null ? question : "");
            }
            Integer type2 = placementQuestion2.getType();
            if (type2 != null && type2.intValue() == 2) {
                FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding6 = get_binding();
                LinearLayout linearLayout = fragmentPlacementSurveyQuestionsBinding6 != null ? fragmentPlacementSurveyQuestionsBinding6.multipleAnswerLyt : null;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding7 = get_binding();
                LinearLayout linearLayout2 = fragmentPlacementSurveyQuestionsBinding7 != null ? fragmentPlacementSurveyQuestionsBinding7.descriptiveAnswerLyt : null;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
                renderMcqOptions(placementQuestion2);
            } else {
                FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding8 = get_binding();
                LinearLayout linearLayout3 = fragmentPlacementSurveyQuestionsBinding8 != null ? fragmentPlacementSurveyQuestionsBinding8.multipleAnswerLyt : null;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                }
                FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding9 = get_binding();
                LinearLayout linearLayout4 = fragmentPlacementSurveyQuestionsBinding9 != null ? fragmentPlacementSurveyQuestionsBinding9.descriptiveAnswerLyt : null;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(0);
                }
                String answerText = placementQuestion2.getAnswerText();
                String str = answerText != null ? answerText : "";
                this.isSettingText = true;
                FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding10 = get_binding();
                if (fragmentPlacementSurveyQuestionsBinding10 != null && (textInputEditText2 = fragmentPlacementSurveyQuestionsBinding10.etDescriptive) != null) {
                    textInputEditText2.setText(str);
                }
                FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding11 = get_binding();
                if (fragmentPlacementSurveyQuestionsBinding11 != null && (textInputEditText = fragmentPlacementSurveyQuestionsBinding11.etDescriptive) != null) {
                    textInputEditText.setSelection(str.length());
                }
                this.isSettingText = false;
            }
            FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding12 = get_binding();
            MaterialButton materialButton2 = fragmentPlacementSurveyQuestionsBinding12 != null ? fragmentPlacementSurveyQuestionsBinding12.backBtn : null;
            if (materialButton2 != null) {
                materialButton2.setVisibility(index > 0 ? 0 : 4);
            }
            if (index == this.questionsList.size() - 1) {
                FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding13 = get_binding();
                MaterialButton materialButton3 = fragmentPlacementSurveyQuestionsBinding13 != null ? fragmentPlacementSurveyQuestionsBinding13.nextBtn : null;
                if (materialButton3 != null) {
                    materialButton3.setVisibility(8);
                }
                FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding14 = get_binding();
                materialButton = fragmentPlacementSurveyQuestionsBinding14 != null ? fragmentPlacementSurveyQuestionsBinding14.finishBtn : null;
                if (materialButton == null) {
                    return;
                }
                materialButton.setVisibility(0);
                return;
            }
            FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding15 = get_binding();
            MaterialButton materialButton4 = fragmentPlacementSurveyQuestionsBinding15 != null ? fragmentPlacementSurveyQuestionsBinding15.nextBtn : null;
            if (materialButton4 != null) {
                materialButton4.setVisibility(0);
            }
            FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding16 = get_binding();
            materialButton = fragmentPlacementSurveyQuestionsBinding16 != null ? fragmentPlacementSurveyQuestionsBinding16.finishBtn : null;
            if (materialButton == null) {
                return;
            }
            materialButton.setVisibility(8);
        }
    }

    private final void renderMcqOptions(final PlacementQuestion question) {
        RadioGroup radioGroup;
        FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding = get_binding();
        if (fragmentPlacementSurveyQuestionsBinding == null || (radioGroup = fragmentPlacementSurveyQuestionsBinding.rgOptions) == null) {
            return;
        }
        radioGroup.removeAllViews();
        radioGroup.setOnCheckedChangeListener(null);
        ArrayList<PlacementQuestionOption> options = question.getOptions();
        if (options == null) {
            options = new ArrayList<>();
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        Typeface font = ResourcesCompat.getFont(contextRequireContext, R.font.poppins_regular);
        float f = getResources().getDisplayMetrics().density;
        for (PlacementQuestionOption placementQuestionOption : options) {
            Integer optionId = placementQuestionOption.getOptionId();
            if (optionId != null) {
                int iIntValue = optionId.intValue();
                RadioButton radioButton = new RadioButton(contextRequireContext);
                radioButton.setId(iIntValue);
                String optionText = placementQuestionOption.getOptionText();
                if (optionText == null) {
                    optionText = "";
                }
                radioButton.setText(optionText);
                radioButton.setTypeface(font);
                radioButton.setTextSize(2, 13.0f);
                radioButton.setTextColor(Color.parseColor("#2C2C2A"));
                radioButton.setButtonDrawable((Drawable) null);
                radioButton.setBackgroundResource(R.drawable.bg_option_selector);
                int i = (int) (14 * f);
                int i2 = (int) (10 * f);
                radioButton.setPadding(i, i2, i, i2);
                RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-1, -2);
                layoutParams.bottomMargin = (int) (8 * f);
                radioButton.setLayoutParams(layoutParams);
                Integer selectedOptionId = question.getSelectedOptionId();
                radioButton.setChecked(selectedOptionId != null && selectedOptionId.intValue() == iIntValue);
                radioGroup.addView(radioButton);
            }
        }
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsFragment$$ExternalSyntheticLambda7
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i3) {
                PlacementSurveyQuestionsFragment.renderMcqOptions$lambda$10(question, this, radioGroup2, i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderMcqOptions$lambda$10(PlacementQuestion question, PlacementSurveyQuestionsFragment this$0, RadioGroup radioGroup, int i) {
        Intrinsics.checkNotNullParameter(question, "$question");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(radioGroup, "<anonymous parameter 0>");
        if (i != -1) {
            question.setSelectedOptionId(Integer.valueOf(i));
            this$0.getNumberAdapter().notifyItemChanged(this$0.currentQuestionIndex);
        }
    }

    @Override // in.etuwa.app.ui.placement.survey.questions.PlacementQuestionNumberAdapter.QuestionNumberCallBack
    public void onQuestionSelected(int position) {
        saveCurrentAnswer();
        this.currentQuestionIndex = position;
        displayQuestion(position);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    private final void confirmAndSubmit() {
        ArrayList<PlacementQuestion> arrayList = this.questionsList;
        int i = 0;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            int i2 = 0;
            for (PlacementQuestion placementQuestion : arrayList) {
                Integer type = placementQuestion.getType();
                boolean z = true;
                if (type == null || type.intValue() != 2 || placementQuestion.getSelectedOptionId() != null) {
                    Integer type2 = placementQuestion.getType();
                    if (type2 != null && type2.intValue() == 1) {
                        String answerText = placementQuestion.getAnswerText();
                        if (!(answerText == null || StringsKt.isBlank(answerText))) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                }
                if (z && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i = i2;
        }
        if (i > 0) {
            new AlertDialog.Builder(requireContext()).setTitle("Submit Feedback").setMessage("You have " + i + " unanswered question(s). Do you want to submit your feedback now?").setPositiveButton("Submit", new DialogInterface.OnClickListener() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsFragment$$ExternalSyntheticLambda4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    PlacementSurveyQuestionsFragment.confirmAndSubmit$lambda$12(this.f$0, dialogInterface, i3);
                }
            }).setNegativeButton("Review", (DialogInterface.OnClickListener) null).show();
            return;
        }
        new AlertDialog.Builder(requireContext()).setTitle("Submit Feedback").setMessage("Are you sure you want to submit your training feedback?").setPositiveButton("Yes, Submit", new DialogInterface.OnClickListener() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsFragment$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                PlacementSurveyQuestionsFragment.confirmAndSubmit$lambda$13(this.f$0, dialogInterface, i3);
            }
        }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void confirmAndSubmit$lambda$12(PlacementSurveyQuestionsFragment this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.doSubmit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void confirmAndSubmit$lambda$13(PlacementSurveyQuestionsFragment this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.doSubmit();
    }

    private final void doSubmit() {
        View root;
        Integer intOrNull = StringsKt.toIntOrNull(this.trainingId);
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
        Integer intOrNull2 = StringsKt.toIntOrNull(this.surveyId);
        int iIntValue2 = intOrNull2 != null ? intOrNull2.intValue() : 0;
        ArrayList arrayList = new ArrayList();
        for (PlacementQuestion placementQuestion : this.questionsList) {
            Integer questionId = placementQuestion.getQuestionId();
            if (questionId != null) {
                int iIntValue3 = questionId.intValue();
                Integer type = placementQuestion.getType();
                if (type != null && type.intValue() == 2 && placementQuestion.getSelectedOptionId() != null) {
                    arrayList.add(new PlacementFeedbackAnswer(iIntValue3, placementQuestion.getSelectedOptionId(), null, 4, null));
                } else {
                    Integer type2 = placementQuestion.getType();
                    if (type2 != null) {
                        boolean z = true;
                        if (type2.intValue() == 1) {
                            String answerText = placementQuestion.getAnswerText();
                            if (answerText != null && !StringsKt.isBlank(answerText)) {
                                z = false;
                            }
                            if (!z) {
                                String answerText2 = placementQuestion.getAnswerText();
                                Intrinsics.checkNotNull(answerText2);
                                arrayList.add(new PlacementFeedbackAnswer(iIntValue3, null, StringsKt.trim((CharSequence) answerText2).toString(), 2, null));
                            }
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding = get_binding();
            if (fragmentPlacementSurveyQuestionsBinding == null || (root = fragmentPlacementSurveyQuestionsBinding.getRoot()) == null) {
                return;
            }
            ToastExtKt.showErrorToast(root, "Please answer at least one question before submitting.");
            return;
        }
        getViewModel().submitPlacementFeedback(new SubmitPlacementFeedbackRequest(iIntValue, iIntValue2, arrayList));
    }

    private final void listenSubmitResponse() {
        getViewModel().getSubmitResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PlacementSurveyQuestionsFragment.listenSubmitResponse$lambda$15(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenSubmitResponse$lambda$15(PlacementSurveyQuestionsFragment this$0, Resource resource) {
        View root;
        View root2;
        View root3;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i != 1) {
            if (i == 2) {
                this$0.showProgress();
                return;
            }
            if (i == 3) {
                this$0.hideProgress();
                return;
            }
            if (i != 4) {
                return;
            }
            this$0.hideProgress();
            FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding = this$0.get_binding();
            if (fragmentPlacementSurveyQuestionsBinding == null || (root3 = fragmentPlacementSurveyQuestionsBinding.getRoot()) == null) {
                return;
            }
            String message = resource.getMessage();
            if (message == null) {
                message = "An error occurred while submitting feedback.";
            }
            ToastExtKt.showErrorToast(root3, message);
            return;
        }
        this$0.hideProgress();
        SubmitPlacementFeedbackResponse submitPlacementFeedbackResponse = (SubmitPlacementFeedbackResponse) resource.getData();
        if (submitPlacementFeedbackResponse != null) {
            if (submitPlacementFeedbackResponse.getLogin() && submitPlacementFeedbackResponse.getSuccess()) {
                FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding2 = this$0.get_binding();
                if (fragmentPlacementSurveyQuestionsBinding2 != null && (root2 = fragmentPlacementSurveyQuestionsBinding2.getRoot()) != null) {
                    Intrinsics.checkNotNullExpressionValue(root2, "root");
                    String message2 = submitPlacementFeedbackResponse.getMessage();
                    if (message2 == null) {
                        message2 = "Feedback submitted successfully.";
                    }
                    ToastExtKt.showSuccessToast(root2, message2);
                }
                this$0.getParentFragmentManager().popBackStack();
                return;
            }
            FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding3 = this$0.get_binding();
            if (fragmentPlacementSurveyQuestionsBinding3 == null || (root = fragmentPlacementSurveyQuestionsBinding3.getRoot()) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(root, "root");
            String message3 = submitPlacementFeedbackResponse.getMessage();
            if (message3 == null) {
                message3 = "Submission failed.";
            }
            ToastExtKt.showErrorToast(root, message3);
        }
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding = get_binding();
        if (fragmentPlacementSurveyQuestionsBinding == null || (recyclerView = fragmentPlacementSurveyQuestionsBinding.rvQuestionNo) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        FragmentPlacementSurveyQuestionsBinding fragmentPlacementSurveyQuestionsBinding = get_binding();
        if (fragmentPlacementSurveyQuestionsBinding == null || (recyclerView = fragmentPlacementSurveyQuestionsBinding.rvQuestionNo) == null) {
            return;
        }
        RecycleExtKt.hide(recyclerView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof MainCallBackListener) {
            this.listener = (MainCallBackListener) context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = null;
        getNumberAdapter().setQuestionNumberCallBack(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }
}