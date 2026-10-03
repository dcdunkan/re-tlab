package in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.exifinterface.media.ExifInterface;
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
import com.google.firebase.sessions.settings.RemoteSettings;
import com.itextpdf.svg.SvgConstants;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import in.etuwa.app.R;
import in.etuwa.app.data.model.survey.SubmitResponse;
import in.etuwa.app.data.model.survey.SurveyQuestion;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.FragmentTeacherSurveyQuestionsBinding;
import in.etuwa.app.helper.MainCallBackListener;
import in.etuwa.app.ui.attendance.bydaynew.attendaceday.AttendanceDayDialogKt;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.ui.chat.reply.CommentReplyDialogKt;
import in.etuwa.app.ui.leave.student.StudentLeaveAdapter;
import in.etuwa.app.ui.message.reply.ReplyDialogKt;
import in.etuwa.app.ui.survey.teachersurvey.teachersurveyquestions.TeacherSurveyQuestionViewModel;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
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

/* JADX INFO: compiled from: CourseSurveyQuestionFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CourseSurveyQuestionFragment extends BaseFragment implements CourseSurveyQuestionAdapter.SurveyCallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentTeacherSurveyQuestionsBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private final List<String> attendedOrNot;
    private boolean flag;
    private int i;
    private String id;
    private String image;
    private String lastDesc;
    private MainCallBackListener listener;
    private boolean mandatoryFlag;
    private final List<String> mandatoryQuestions;
    private String option;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private String remarks;
    private String semester;
    private String strength;
    private String subject;
    private String subjectId;
    private final HashMap<String, String> submitAnswer;
    private List<String> surveyAnswers;
    private boolean surveyFlag;
    private ArrayList<SurveyQuestion> surveyResponse;
    private String teacherId;
    private String teacherName;

    /* JADX INFO: renamed from: teacherSurveyQuestionViewModel$delegate, reason: from kotlin metadata */
    private final Lazy teacherSurveyQuestionViewModel;

    /* JADX INFO: compiled from: CourseSurveyQuestionFragment.kt */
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
    public static final CourseSurveyQuestionFragment newInstance(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        return INSTANCE.newInstance(str, str2, str3, str4, str5, str6, z, str7);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public CourseSurveyQuestionFragment() {
        final CourseSurveyQuestionFragment courseSurveyQuestionFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return courseSurveyQuestionFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(courseSurveyQuestionFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.teacherSurveyQuestionViewModel = FragmentViewModelLazyKt.createViewModelLazy(courseSurveyQuestionFragment, Reflection.getOrCreateKotlinClass(TeacherSurveyQuestionViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(TeacherSurveyQuestionViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final CourseSurveyQuestionFragment courseSurveyQuestionFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = courseSurveyQuestionFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b2, b3);
            }
        });
        this.surveyAnswers = new ArrayList();
        this.option = "";
        this.submitAnswer = new HashMap<>();
        this.mandatoryQuestions = new ArrayList();
        this.attendedOrNot = new ArrayList();
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<CourseSurveyQuestionAdapter>() { // from class: in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final CourseSurveyQuestionAdapter invoke() {
                ComponentCallbacks componentCallbacks = courseSurveyQuestionFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(CourseSurveyQuestionAdapter.class), b4, b5);
            }
        });
        this.strength = "";
        this.remarks = "";
        this.lastDesc = "";
        this.image = "";
        this.semester = "";
        this.subject = "";
        this.teacherName = "";
    }

    private final TeacherSurveyQuestionViewModel getTeacherSurveyQuestionViewModel() {
        return (TeacherSurveyQuestionViewModel) this.teacherSurveyQuestionViewModel.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final FragmentTeacherSurveyQuestionsBinding get_binding() {
        return this._binding;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    public final HashMap<String, String> getSubmitAnswer() {
        return this.submitAnswer;
    }

    public final List<String> getMandatoryQuestions() {
        return this.mandatoryQuestions;
    }

    public final List<String> getAttendedOrNot() {
        return this.attendedOrNot;
    }

    private final CourseSurveyQuestionAdapter getAdapter() {
        return (CourseSurveyQuestionAdapter) this.adapter.getValue();
    }

    public final String getStrength() {
        return this.strength;
    }

    public final void setStrength(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.strength = str;
    }

    public final String getRemarks() {
        return this.remarks;
    }

    public final void setRemarks(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.remarks = str;
    }

    public final String getLastDesc() {
        return this.lastDesc;
    }

    public final void setLastDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastDesc = str;
    }

    public final String getImage() {
        return this.image;
    }

    public final void setImage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.image = str;
    }

    public final String getSemester() {
        return this.semester;
    }

    public final void setSemester(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.semester = str;
    }

    public final String getSubject() {
        return this.subject;
    }

    public final void setSubject(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subject = str;
    }

    public final boolean getSurveyFlag() {
        return this.surveyFlag;
    }

    public final void setSurveyFlag(boolean z) {
        this.surveyFlag = z;
    }

    public final boolean getMandatoryFlag() {
        return this.mandatoryFlag;
    }

    public final void setMandatoryFlag(boolean z) {
        this.mandatoryFlag = z;
    }

    public final String getTeacherName() {
        return this.teacherName;
    }

    public final void setTeacherName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.teacherName = str;
    }

    /* JADX INFO: compiled from: CourseSurveyQuestionFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JT\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0007¨\u0006\u000f"}, d2 = {"Lin/etuwa/app/ui/survey/teachersurvey/coursesurveyquestions/CourseSurveyQuestionFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/survey/teachersurvey/coursesurveyquestions/CourseSurveyQuestionFragment;", "id", "", "teacherId", "subjectId", SvgConstants.Tags.IMAGE, AttendanceDayDialogKt.ARG_SEM, "subject", "flag", "", "teacherName", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CourseSurveyQuestionFragment newInstance(String id, String teacherId, String subjectId, String image, String semester, String subject, boolean flag, String teacherName) {
            Intrinsics.checkNotNullParameter(teacherName, "teacherName");
            CourseSurveyQuestionFragment courseSurveyQuestionFragment = new CourseSurveyQuestionFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", id);
            bundle.putString(ReplyDialogKt.ARG_SENDER_ID, teacherId);
            bundle.putString(CommentReplyDialogKt.ARG_SUB_ID, subjectId);
            bundle.putString(CommentReplyDialogKt.ARG_IMG, image);
            bundle.putString(AttendanceDayDialogKt.ARG_SEM, semester);
            bundle.putString("sub", subject);
            bundle.putBoolean("flag", flag);
            bundle.putString("date", teacherName);
            courseSurveyQuestionFragment.setArguments(bundle);
            return courseSurveyQuestionFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.id = arguments.getString("id");
            this.teacherId = arguments.getString(ReplyDialogKt.ARG_SENDER_ID);
            this.subjectId = arguments.getString(CommentReplyDialogKt.ARG_SUB_ID);
            String string = arguments.getString(CommentReplyDialogKt.ARG_IMG);
            Intrinsics.checkNotNull(string);
            this.image = string;
            String string2 = arguments.getString(AttendanceDayDialogKt.ARG_SEM);
            Intrinsics.checkNotNull(string2);
            this.semester = string2;
            String string3 = arguments.getString("sub");
            Intrinsics.checkNotNull(string3);
            this.subject = string3;
            this.surveyFlag = arguments.getBoolean("flag");
            String string4 = arguments.getString("date");
            Intrinsics.checkNotNull(string4);
            this.teacherName = string4;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentTeacherSurveyQuestionsBinding.inflate(inflater, container, false);
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding = get_binding();
        if (fragmentTeacherSurveyQuestionsBinding != null) {
            fragmentTeacherSurveyQuestionsBinding.setTeacherSurveyQuestionViewModel(getTeacherSurveyQuestionViewModel());
        }
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding2 = get_binding();
        if (fragmentTeacherSurveyQuestionsBinding2 != null) {
            fragmentTeacherSurveyQuestionsBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding3 = get_binding();
        if (fragmentTeacherSurveyQuestionsBinding3 != null) {
            return fragmentTeacherSurveyQuestionsBinding3.getRoot();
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
        MaterialButton materialButton;
        MaterialButton materialButton2;
        MaterialButton materialButton3;
        RadioGroup radioGroup;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle("Teacher Survey Questions");
        }
        hideBaseView();
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding = get_binding();
        TextView textView = fragmentTeacherSurveyQuestionsBinding != null ? fragmentTeacherSurveyQuestionsBinding.surveyText : null;
        if (textView != null) {
            textView.setText("Course Exit Survey");
        }
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding2 = get_binding();
        RecyclerView recyclerView = fragmentTeacherSurveyQuestionsBinding2 != null ? fragmentTeacherSurveyQuestionsBinding2.rvQuestionNo : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        getAdapter().setSurveyCallBack(this);
        getPreference().setNewLogin(false);
        listenResponse();
        listenAnswerResponse();
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding3 = get_binding();
        MaterialButton materialButton4 = fragmentTeacherSurveyQuestionsBinding3 != null ? fragmentTeacherSurveyQuestionsBinding3.backBtn : null;
        if (materialButton4 != null) {
            materialButton4.setVisibility(4);
        }
        String str = this.teacherId;
        Intrinsics.checkNotNull(str);
        if (Intrinsics.areEqual(str, "")) {
            TeacherSurveyQuestionViewModel teacherSurveyQuestionViewModel = getTeacherSurveyQuestionViewModel();
            String str2 = this.id;
            Intrinsics.checkNotNull(str2);
            teacherSurveyQuestionViewModel.getGenSurveyQuestionList(str2);
        } else {
            TeacherSurveyQuestionViewModel teacherSurveyQuestionViewModel2 = getTeacherSurveyQuestionViewModel();
            String str3 = this.id;
            Intrinsics.checkNotNull(str3);
            String str4 = this.teacherId;
            Intrinsics.checkNotNull(str4);
            String str5 = this.subjectId;
            Intrinsics.checkNotNull(str5);
            teacherSurveyQuestionViewModel2.getSurveyQuestionListList(str3, str4, str5);
        }
        if (!this.surveyFlag) {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding4 = get_binding();
            TextView textView2 = fragmentTeacherSurveyQuestionsBinding4 != null ? fragmentTeacherSurveyQuestionsBinding4.subTv : null;
            if (textView2 != null) {
                textView2.setText(this.teacherName);
            }
        } else {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding5 = get_binding();
            TextView textView3 = fragmentTeacherSurveyQuestionsBinding5 != null ? fragmentTeacherSurveyQuestionsBinding5.subTv : null;
            if (textView3 != null) {
                textView3.setText(this.teacherName + " - " + this.subject);
            }
        }
        if (StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "mbits", false, 2, (Object) null)) {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding6 = get_binding();
            CardView cardView = fragmentTeacherSurveyQuestionsBinding6 != null ? fragmentTeacherSurveyQuestionsBinding6.mbitsLyt : null;
            if (cardView != null) {
                cardView.setVisibility(0);
            }
            if (this.image.length() > 0) {
                RequestCreator requestCreatorFit = Picasso.get().load(this.image).placeholder(R.drawable.ic_user_profile).error(R.drawable.ic_user_profile).fit();
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding7 = get_binding();
                ImageView imageView = fragmentTeacherSurveyQuestionsBinding7 != null ? fragmentTeacherSurveyQuestionsBinding7.teacherImg : null;
                Intrinsics.checkNotNull(imageView);
                requestCreatorFit.into(imageView);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding8 = get_binding();
            TextView textView4 = fragmentTeacherSurveyQuestionsBinding8 != null ? fragmentTeacherSurveyQuestionsBinding8.semTv : null;
            if (textView4 != null) {
                textView4.setText(this.semester);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding9 = get_binding();
            TextView textView5 = fragmentTeacherSurveyQuestionsBinding9 != null ? fragmentTeacherSurveyQuestionsBinding9.subTv : null;
            if (textView5 != null) {
                textView5.setText(this.subject);
            }
        } else {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding10 = get_binding();
            CardView cardView2 = fragmentTeacherSurveyQuestionsBinding10 != null ? fragmentTeacherSurveyQuestionsBinding10.mbitsLyt : null;
            if (cardView2 != null) {
                cardView2.setVisibility(8);
            }
        }
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding11 = get_binding();
        if (fragmentTeacherSurveyQuestionsBinding11 != null && (radioGroup = fragmentTeacherSurveyQuestionsBinding11.teacherSurveyQuestionsMultiple) != null) {
            radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionFragment$$ExternalSyntheticLambda1
                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup2, int i) {
                    CourseSurveyQuestionFragment.setUp$lambda$1(this.f$0, radioGroup2, i);
                }
            });
        }
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding12 = get_binding();
        if (fragmentTeacherSurveyQuestionsBinding12 != null && (materialButton3 = fragmentTeacherSurveyQuestionsBinding12.nextBtn) != null) {
            materialButton3.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CourseSurveyQuestionFragment.setUp$lambda$2(this.f$0, view);
                }
            });
        }
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding13 = get_binding();
        if (fragmentTeacherSurveyQuestionsBinding13 != null && (materialButton2 = fragmentTeacherSurveyQuestionsBinding13.backBtn) != null) {
            materialButton2.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CourseSurveyQuestionFragment.setUp$lambda$3(this.f$0, view);
                }
            });
        }
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding14 = get_binding();
        if (fragmentTeacherSurveyQuestionsBinding14 == null || (materialButton = fragmentTeacherSurveyQuestionsBinding14.finishBtn) == null) {
            return;
        }
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CourseSurveyQuestionFragment.setUp$lambda$4(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(CourseSurveyQuestionFragment this$0, RadioGroup radioGroup, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(radioGroup, "radioGroup");
        if (radioGroup.getCheckedRadioButtonId() == R.id.option_1) {
            this$0.option = "0";
            System.out.println();
        } else if (radioGroup.getCheckedRadioButtonId() == R.id.option_2) {
            this$0.option = StudentLeaveAdapter.LEAVE_TYPE_ADVANCE;
        } else if (radioGroup.getCheckedRadioButtonId() == R.id.option_3) {
            this$0.option = "2";
        } else if (radioGroup.getCheckedRadioButtonId() == R.id.option_4) {
            this$0.option = ExifInterface.GPS_MEASUREMENT_3D;
        } else if (radioGroup.getCheckedRadioButtonId() == R.id.option_5) {
            this$0.option = "4";
        }
        try {
            if (!Intrinsics.areEqual(this$0.teacherId, "")) {
                int i2 = this$0.i;
                ArrayList<SurveyQuestion> arrayList = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList);
                if (i2 == arrayList.size() - 3) {
                    System.out.println((Object) "option");
                    System.out.println((Object) this$0.option);
                    System.out.println(this$0.i);
                    System.out.println((Object) "option");
                    return;
                }
                int i3 = this$0.i;
                ArrayList<SurveyQuestion> arrayList2 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList2);
                if (i3 > arrayList2.size() - 2) {
                    return;
                }
                this$0.surveyAnswers.set(this$0.i, this$0.option);
                this$0.option = "";
                System.out.println((Object) "");
            } else {
                int i4 = this$0.i;
                ArrayList<SurveyQuestion> arrayList3 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList3);
                if (i4 == arrayList3.size() - 2) {
                    System.out.println((Object) "option");
                    System.out.println((Object) this$0.option);
                    System.out.println(this$0.i);
                    System.out.println((Object) "option");
                    return;
                }
                int i5 = this$0.i;
                ArrayList<SurveyQuestion> arrayList4 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList4);
                if (i5 > arrayList4.size() - 1) {
                    return;
                }
                this$0.surveyAnswers.set(this$0.i, this$0.option);
                this$0.option = "";
                System.out.println((Object) "");
            }
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:1000:0x117e  */
    /* JADX WARN: Code duplicated, block: B:1002:0x1184  */
    /* JADX WARN: Code duplicated, block: B:1003:0x1187  */
    /* JADX WARN: Code duplicated, block: B:1007:0x118c  */
    /* JADX WARN: Code duplicated, block: B:1010:0x1195  */
    /* JADX WARN: Code duplicated, block: B:1011:0x1198  */
    /* JADX WARN: Code duplicated, block: B:1014:0x119c  */
    /* JADX WARN: Code duplicated, block: B:1017:0x11a5  */
    /* JADX WARN: Code duplicated, block: B:1018:0x11a8  */
    /* JADX WARN: Code duplicated, block: B:1021:0x11ac  */
    /* JADX WARN: Code duplicated, block: B:1024:0x11b5  */
    /* JADX WARN: Code duplicated, block: B:1025:0x11b8  */
    /* JADX WARN: Code duplicated, block: B:1028:0x11bc  */
    /* JADX WARN: Code duplicated, block: B:1031:0x11c5  */
    /* JADX WARN: Code duplicated, block: B:1032:0x11c8  */
    /* JADX WARN: Code duplicated, block: B:1035:0x11cc  */
    /* JADX WARN: Code duplicated, block: B:1038:0x11d7  */
    /* JADX WARN: Code duplicated, block: B:1039:0x11da  */
    /* JADX WARN: Code duplicated, block: B:1042:0x11de  */
    /* JADX WARN: Code duplicated, block: B:1045:0x120b  */
    /* JADX WARN: Code duplicated, block: B:1046:0x120e  */
    /* JADX WARN: Code duplicated, block: B:1049:0x1212  */
    /* JADX WARN: Code duplicated, block: B:1052:0x123f  */
    /* JADX WARN: Code duplicated, block: B:1053:0x1242  */
    /* JADX WARN: Code duplicated, block: B:1056:0x1246  */
    /* JADX WARN: Code duplicated, block: B:1059:0x1273  */
    /* JADX WARN: Code duplicated, block: B:1060:0x1276  */
    /* JADX WARN: Code duplicated, block: B:1063:0x127b  */
    /* JADX WARN: Code duplicated, block: B:1064:0x12a6  */
    /* JADX WARN: Code duplicated, block: B:1066:0x12c1  */
    /* JADX WARN: Code duplicated, block: B:1068:0x12c7  */
    /* JADX WARN: Code duplicated, block: B:1069:0x12ca  */
    /* JADX WARN: Code duplicated, block: B:1073:0x12cf  */
    /* JADX WARN: Code duplicated, block: B:1076:0x12d8  */
    /* JADX WARN: Code duplicated, block: B:1077:0x12db  */
    /* JADX WARN: Code duplicated, block: B:1080:0x12df  */
    /* JADX WARN: Code duplicated, block: B:1083:0x12e8  */
    /* JADX WARN: Code duplicated, block: B:1084:0x12eb  */
    /* JADX WARN: Code duplicated, block: B:1087:0x12ef  */
    /* JADX WARN: Code duplicated, block: B:1090:0x12f8  */
    /* JADX WARN: Code duplicated, block: B:1091:0x12fb  */
    /* JADX WARN: Code duplicated, block: B:1094:0x12ff  */
    /* JADX WARN: Code duplicated, block: B:1097:0x1308  */
    /* JADX WARN: Code duplicated, block: B:1098:0x130b  */
    /* JADX WARN: Code duplicated, block: B:1101:0x130f  */
    /* JADX WARN: Code duplicated, block: B:1104:0x1318  */
    /* JADX WARN: Code duplicated, block: B:1105:0x131b  */
    /* JADX WARN: Code duplicated, block: B:1108:0x131f  */
    /* JADX WARN: Code duplicated, block: B:1111:0x134c  */
    /* JADX WARN: Code duplicated, block: B:1112:0x134f  */
    /* JADX WARN: Code duplicated, block: B:1115:0x1353  */
    /* JADX WARN: Code duplicated, block: B:1118:0x1380  */
    /* JADX WARN: Code duplicated, block: B:1119:0x1383  */
    /* JADX WARN: Code duplicated, block: B:1122:0x1387  */
    /* JADX WARN: Code duplicated, block: B:1125:0x13b4  */
    /* JADX WARN: Code duplicated, block: B:1126:0x13b7  */
    /* JADX WARN: Code duplicated, block: B:1129:0x13bb  */
    /* JADX WARN: Code duplicated, block: B:1132:0x13ea  */
    /* JADX WARN: Code duplicated, block: B:1133:0x13ed  */
    /* JADX WARN: Code duplicated, block: B:1136:0x13f2  */
    /* JADX WARN: Code duplicated, block: B:287:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:288:0x04da  */
    /* JADX WARN: Code duplicated, block: B:291:0x04de  */
    /* JADX WARN: Code duplicated, block: B:294:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:295:0x0500  */
    /* JADX WARN: Code duplicated, block: B:298:0x0504  */
    /* JADX WARN: Code duplicated, block: B:301:0x050f  */
    /* JADX WARN: Code duplicated, block: B:302:0x0512  */
    /* JADX WARN: Code duplicated, block: B:305:0x0516  */
    /* JADX WARN: Code duplicated, block: B:308:0x0535  */
    /* JADX WARN: Code duplicated, block: B:310:0x053b  */
    /* JADX WARN: Code duplicated, block: B:311:0x053e  */
    /* JADX WARN: Code duplicated, block: B:315:0x0543  */
    /* JADX WARN: Code duplicated, block: B:318:0x054c  */
    /* JADX WARN: Code duplicated, block: B:319:0x054f  */
    /* JADX WARN: Code duplicated, block: B:322:0x0553  */
    /* JADX WARN: Code duplicated, block: B:325:0x055c  */
    /* JADX WARN: Code duplicated, block: B:326:0x055f  */
    /* JADX WARN: Code duplicated, block: B:330:0x0565  */
    /* JADX WARN: Code duplicated, block: B:333:0x056e  */
    /* JADX WARN: Code duplicated, block: B:334:0x0571  */
    /* JADX WARN: Code duplicated, block: B:337:0x0575  */
    /* JADX WARN: Code duplicated, block: B:340:0x057e  */
    /* JADX WARN: Code duplicated, block: B:341:0x0581  */
    /* JADX WARN: Code duplicated, block: B:344:0x0585  */
    /* JADX WARN: Code duplicated, block: B:347:0x058e  */
    /* JADX WARN: Code duplicated, block: B:348:0x0591  */
    /* JADX WARN: Code duplicated, block: B:34:0x010e  */
    /* JADX WARN: Code duplicated, block: B:351:0x0595  */
    /* JADX WARN: Code duplicated, block: B:354:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:355:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:358:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:359:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:361:0x0616  */
    /* JADX WARN: Code duplicated, block: B:363:0x061c  */
    /* JADX WARN: Code duplicated, block: B:364:0x061f  */
    /* JADX WARN: Code duplicated, block: B:368:0x0624  */
    /* JADX WARN: Code duplicated, block: B:36:0x0126  */
    /* JADX WARN: Code duplicated, block: B:371:0x062d  */
    /* JADX WARN: Code duplicated, block: B:372:0x0630  */
    /* JADX WARN: Code duplicated, block: B:375:0x0634  */
    /* JADX WARN: Code duplicated, block: B:378:0x063d  */
    /* JADX WARN: Code duplicated, block: B:379:0x0640  */
    /* JADX WARN: Code duplicated, block: B:382:0x0644  */
    /* JADX WARN: Code duplicated, block: B:385:0x064d  */
    /* JADX WARN: Code duplicated, block: B:386:0x0650  */
    /* JADX WARN: Code duplicated, block: B:38:0x0131  */
    /* JADX WARN: Code duplicated, block: B:390:0x0656  */
    /* JADX WARN: Code duplicated, block: B:393:0x065f  */
    /* JADX WARN: Code duplicated, block: B:394:0x0662  */
    /* JADX WARN: Code duplicated, block: B:397:0x0666  */
    /* JADX WARN: Code duplicated, block: B:400:0x066f  */
    /* JADX WARN: Code duplicated, block: B:401:0x0672  */
    /* JADX WARN: Code duplicated, block: B:404:0x0676  */
    /* JADX WARN: Code duplicated, block: B:407:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:408:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:411:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:414:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:415:0x06da  */
    /* JADX WARN: Code duplicated, block: B:418:0x06df  */
    /* JADX WARN: Code duplicated, block: B:419:0x070a  */
    /* JADX WARN: Code duplicated, block: B:41:0x013a  */
    /* JADX WARN: Code duplicated, block: B:421:0x0727  */
    /* JADX WARN: Code duplicated, block: B:423:0x072d  */
    /* JADX WARN: Code duplicated, block: B:424:0x0730  */
    /* JADX WARN: Code duplicated, block: B:428:0x0735  */
    /* JADX WARN: Code duplicated, block: B:431:0x073e  */
    /* JADX WARN: Code duplicated, block: B:432:0x0741  */
    /* JADX WARN: Code duplicated, block: B:435:0x0745  */
    /* JADX WARN: Code duplicated, block: B:438:0x074e  */
    /* JADX WARN: Code duplicated, block: B:439:0x0751  */
    /* JADX WARN: Code duplicated, block: B:442:0x0755  */
    /* JADX WARN: Code duplicated, block: B:445:0x075e  */
    /* JADX WARN: Code duplicated, block: B:446:0x0761  */
    /* JADX WARN: Code duplicated, block: B:449:0x0765  */
    /* JADX WARN: Code duplicated, block: B:44:0x0148  */
    /* JADX WARN: Code duplicated, block: B:452:0x076e  */
    /* JADX WARN: Code duplicated, block: B:453:0x0771  */
    /* JADX WARN: Code duplicated, block: B:456:0x0775  */
    /* JADX WARN: Code duplicated, block: B:459:0x0780  */
    /* JADX WARN: Code duplicated, block: B:460:0x0783  */
    /* JADX WARN: Code duplicated, block: B:463:0x0787  */
    /* JADX WARN: Code duplicated, block: B:466:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:467:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:470:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:473:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:474:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:477:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:480:0x081c  */
    /* JADX WARN: Code duplicated, block: B:481:0x081f  */
    /* JADX WARN: Code duplicated, block: B:484:0x0824  */
    /* JADX WARN: Code duplicated, block: B:485:0x084f  */
    /* JADX WARN: Code duplicated, block: B:487:0x086a  */
    /* JADX WARN: Code duplicated, block: B:489:0x0870  */
    /* JADX WARN: Code duplicated, block: B:490:0x0873  */
    /* JADX WARN: Code duplicated, block: B:494:0x0878  */
    /* JADX WARN: Code duplicated, block: B:497:0x0881  */
    /* JADX WARN: Code duplicated, block: B:498:0x0884  */
    /* JADX WARN: Code duplicated, block: B:501:0x0888  */
    /* JADX WARN: Code duplicated, block: B:504:0x0891  */
    /* JADX WARN: Code duplicated, block: B:505:0x0894  */
    /* JADX WARN: Code duplicated, block: B:508:0x0898  */
    /* JADX WARN: Code duplicated, block: B:50:0x018f A[Catch: NullPointerException -> 0x01b4, TryCatch #1 {NullPointerException -> 0x01b4, blocks: (B:48:0x0173, B:50:0x018f, B:52:0x0195, B:56:0x019c, B:57:0x01a1, B:59:0x01a7, B:63:0x01ae), top: B:1182:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:511:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:512:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:515:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:518:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:519:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:522:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:525:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:526:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:529:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x0195 A[Catch: NullPointerException -> 0x01b4, TryCatch #1 {NullPointerException -> 0x01b4, blocks: (B:48:0x0173, B:50:0x018f, B:52:0x0195, B:56:0x019c, B:57:0x01a1, B:59:0x01a7, B:63:0x01ae), top: B:1182:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:532:0x08f5  */
    /* JADX WARN: Code duplicated, block: B:533:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:536:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:539:0x0929  */
    /* JADX WARN: Code duplicated, block: B:53:0x0198  */
    /* JADX WARN: Code duplicated, block: B:540:0x092c  */
    /* JADX WARN: Code duplicated, block: B:543:0x0930  */
    /* JADX WARN: Code duplicated, block: B:546:0x095d  */
    /* JADX WARN: Code duplicated, block: B:547:0x0960  */
    /* JADX WARN: Code duplicated, block: B:550:0x0964  */
    /* JADX WARN: Code duplicated, block: B:553:0x0993  */
    /* JADX WARN: Code duplicated, block: B:554:0x0996  */
    /* JADX WARN: Code duplicated, block: B:557:0x099b  */
    /* JADX WARN: Code duplicated, block: B:55:0x019b  */
    /* JADX WARN: Code duplicated, block: B:562:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:564:0x0a02  */
    /* JADX WARN: Code duplicated, block: B:569:0x0a1c  */
    /* JADX WARN: Code duplicated, block: B:56:0x019c A[Catch: NullPointerException -> 0x01b4, TryCatch #1 {NullPointerException -> 0x01b4, blocks: (B:48:0x0173, B:50:0x018f, B:52:0x0195, B:56:0x019c, B:57:0x01a1, B:59:0x01a7, B:63:0x01ae), top: B:1182:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:576:0x0a33  */
    /* JADX WARN: Code duplicated, block: B:577:0x0a36  */
    /* JADX WARN: Code duplicated, block: B:57:0x01a1 A[Catch: NullPointerException -> 0x01b4, TryCatch #1 {NullPointerException -> 0x01b4, blocks: (B:48:0x0173, B:50:0x018f, B:52:0x0195, B:56:0x019c, B:57:0x01a1, B:59:0x01a7, B:63:0x01ae), top: B:1182:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:580:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:583:0x0a5a  */
    /* JADX WARN: Code duplicated, block: B:584:0x0a5d  */
    /* JADX WARN: Code duplicated, block: B:587:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:590:0x0a6b  */
    /* JADX WARN: Code duplicated, block: B:591:0x0a6e  */
    /* JADX WARN: Code duplicated, block: B:594:0x0a72  */
    /* JADX WARN: Code duplicated, block: B:597:0x0a7d  */
    /* JADX WARN: Code duplicated, block: B:598:0x0a80  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a7 A[Catch: NullPointerException -> 0x01b4, TryCatch #1 {NullPointerException -> 0x01b4, blocks: (B:48:0x0173, B:50:0x018f, B:52:0x0195, B:56:0x019c, B:57:0x01a1, B:59:0x01a7, B:63:0x01ae), top: B:1182:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:601:0x0a84  */
    /* JADX WARN: Code duplicated, block: B:60:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:637:0x0bfb A[Catch: NullPointerException -> 0x0c0e, TryCatch #0 {NullPointerException -> 0x0c0e, blocks: (B:626:0x0bb3, B:628:0x0bcf, B:630:0x0be9, B:632:0x0bef, B:636:0x0bf6, B:637:0x0bfb, B:639:0x0c01, B:643:0x0c08), top: B:1181:0x0bb3 }] */
    /* JADX WARN: Code duplicated, block: B:639:0x0c01 A[Catch: NullPointerException -> 0x0c0e, TryCatch #0 {NullPointerException -> 0x0c0e, blocks: (B:626:0x0bb3, B:628:0x0bcf, B:630:0x0be9, B:632:0x0bef, B:636:0x0bf6, B:637:0x0bfb, B:639:0x0c01, B:643:0x0c08), top: B:1181:0x0bb3 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ae A[Catch: NullPointerException -> 0x01b4, TRY_LEAVE, TryCatch #1 {NullPointerException -> 0x01b4, blocks: (B:48:0x0173, B:50:0x018f, B:52:0x0195, B:56:0x019c, B:57:0x01a1, B:59:0x01a7, B:63:0x01ae), top: B:1182:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:640:0x0c04  */
    /* JADX WARN: Code duplicated, block: B:642:0x0c07  */
    /* JADX WARN: Code duplicated, block: B:643:0x0c08 A[Catch: NullPointerException -> 0x0c0e, TRY_LEAVE, TryCatch #0 {NullPointerException -> 0x0c0e, blocks: (B:626:0x0bb3, B:628:0x0bcf, B:630:0x0be9, B:632:0x0bef, B:636:0x0bf6, B:637:0x0bfb, B:639:0x0c01, B:643:0x0c08), top: B:1181:0x0bb3 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:84:0x0201  */
    /* JADX WARN: Code duplicated, block: B:866:0x0f2e  */
    /* JADX WARN: Code duplicated, block: B:867:0x0f31  */
    /* JADX WARN: Code duplicated, block: B:870:0x0f35  */
    /* JADX WARN: Code duplicated, block: B:873:0x0f54  */
    /* JADX WARN: Code duplicated, block: B:874:0x0f57  */
    /* JADX WARN: Code duplicated, block: B:877:0x0f5b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0205  */
    /* JADX WARN: Code duplicated, block: B:880:0x0f66  */
    /* JADX WARN: Code duplicated, block: B:881:0x0f69  */
    /* JADX WARN: Code duplicated, block: B:884:0x0f6d  */
    /* JADX WARN: Code duplicated, block: B:887:0x0f8c  */
    /* JADX WARN: Code duplicated, block: B:889:0x0f92  */
    /* JADX WARN: Code duplicated, block: B:890:0x0f95  */
    /* JADX WARN: Code duplicated, block: B:894:0x0f9a  */
    /* JADX WARN: Code duplicated, block: B:897:0x0fa3  */
    /* JADX WARN: Code duplicated, block: B:898:0x0fa6  */
    /* JADX WARN: Code duplicated, block: B:901:0x0faa  */
    /* JADX WARN: Code duplicated, block: B:904:0x0fb3  */
    /* JADX WARN: Code duplicated, block: B:905:0x0fb6  */
    /* JADX WARN: Code duplicated, block: B:909:0x0fbc  */
    /* JADX WARN: Code duplicated, block: B:912:0x0fc5  */
    /* JADX WARN: Code duplicated, block: B:913:0x0fc8  */
    /* JADX WARN: Code duplicated, block: B:916:0x0fcc  */
    /* JADX WARN: Code duplicated, block: B:919:0x0fd5  */
    /* JADX WARN: Code duplicated, block: B:920:0x0fd8  */
    /* JADX WARN: Code duplicated, block: B:923:0x0fdc  */
    /* JADX WARN: Code duplicated, block: B:926:0x0fe5  */
    /* JADX WARN: Code duplicated, block: B:927:0x0fe8  */
    /* JADX WARN: Code duplicated, block: B:930:0x0fec  */
    /* JADX WARN: Code duplicated, block: B:933:0x101b  */
    /* JADX WARN: Code duplicated, block: B:934:0x101e  */
    /* JADX WARN: Code duplicated, block: B:937:0x1023  */
    /* JADX WARN: Code duplicated, block: B:938:0x104e  */
    /* JADX WARN: Code duplicated, block: B:940:0x106d  */
    /* JADX WARN: Code duplicated, block: B:942:0x1073  */
    /* JADX WARN: Code duplicated, block: B:943:0x1076  */
    /* JADX WARN: Code duplicated, block: B:947:0x107b  */
    /* JADX WARN: Code duplicated, block: B:950:0x1084  */
    /* JADX WARN: Code duplicated, block: B:951:0x1087  */
    /* JADX WARN: Code duplicated, block: B:954:0x108b  */
    /* JADX WARN: Code duplicated, block: B:957:0x1094  */
    /* JADX WARN: Code duplicated, block: B:958:0x1097  */
    /* JADX WARN: Code duplicated, block: B:961:0x109b  */
    /* JADX WARN: Code duplicated, block: B:964:0x10a4  */
    /* JADX WARN: Code duplicated, block: B:965:0x10a7  */
    /* JADX WARN: Code duplicated, block: B:969:0x10ad  */
    /* JADX WARN: Code duplicated, block: B:972:0x10b6  */
    /* JADX WARN: Code duplicated, block: B:973:0x10b9  */
    /* JADX WARN: Code duplicated, block: B:976:0x10bd  */
    /* JADX WARN: Code duplicated, block: B:979:0x10c6  */
    /* JADX WARN: Code duplicated, block: B:980:0x10c9  */
    /* JADX WARN: Code duplicated, block: B:983:0x10cd  */
    /* JADX WARN: Code duplicated, block: B:986:0x10fa  */
    /* JADX WARN: Code duplicated, block: B:987:0x10fd  */
    /* JADX WARN: Code duplicated, block: B:990:0x1101  */
    /* JADX WARN: Code duplicated, block: B:993:0x112e  */
    /* JADX WARN: Code duplicated, block: B:994:0x1131  */
    /* JADX WARN: Code duplicated, block: B:997:0x1136  */
    /* JADX WARN: Code duplicated, block: B:998:0x1161  */
    /* JADX WARN: Instruction removed from duplicated block: B:291:0x04de, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:580:0x0a3a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:601:0x0a84, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:870:0x0f35, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x0205, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v38, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r1v455 */
    /* JADX WARN: Type inference failed for: r1v456, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v468 */
    /* JADX WARN: Type inference failed for: r1v469, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v510 */
    /* JADX WARN: Type inference failed for: r1v511, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v513 */
    /* JADX WARN: Type inference failed for: r1v514, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v555 */
    /* JADX WARN: Type inference failed for: r1v556, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v559 */
    /* JADX WARN: Type inference failed for: r1v560, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v563 */
    /* JADX WARN: Type inference failed for: r1v564, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v567 */
    /* JADX WARN: Type inference failed for: r1v568, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v571 */
    /* JADX WARN: Type inference failed for: r1v572, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v578 */
    /* JADX WARN: Type inference failed for: r1v579, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v581 */
    /* JADX WARN: Type inference failed for: r1v582, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v604 */
    /* JADX WARN: Type inference failed for: r1v605, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v607 */
    /* JADX WARN: Type inference failed for: r1v608, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v610 */
    /* JADX WARN: Type inference failed for: r1v611, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v613 */
    /* JADX WARN: Type inference failed for: r1v614, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v616 */
    /* JADX WARN: Type inference failed for: r1v617, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v619 */
    /* JADX WARN: Type inference failed for: r1v620, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v622 */
    /* JADX WARN: Type inference failed for: r1v623, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v625 */
    /* JADX WARN: Type inference failed for: r1v626, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v628 */
    /* JADX WARN: Type inference failed for: r1v629, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v649 */
    /* JADX WARN: Type inference failed for: r1v650, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v652 */
    /* JADX WARN: Type inference failed for: r1v653, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v655 */
    /* JADX WARN: Type inference failed for: r1v656, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v658 */
    /* JADX WARN: Type inference failed for: r1v659, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v661 */
    /* JADX WARN: Type inference failed for: r1v662, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v664 */
    /* JADX WARN: Type inference failed for: r1v665, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v667 */
    /* JADX WARN: Type inference failed for: r1v668, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v670 */
    /* JADX WARN: Type inference failed for: r1v671, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v690 */
    /* JADX WARN: Type inference failed for: r1v691, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v693 */
    /* JADX WARN: Type inference failed for: r1v694, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v696 */
    /* JADX WARN: Type inference failed for: r1v697, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v699 */
    /* JADX WARN: Type inference failed for: r1v700, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v702 */
    /* JADX WARN: Type inference failed for: r1v703, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v705 */
    /* JADX WARN: Type inference failed for: r1v706, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v708 */
    /* JADX WARN: Type inference failed for: r1v709, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v727 */
    /* JADX WARN: Type inference failed for: r1v728, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v730 */
    /* JADX WARN: Type inference failed for: r1v731, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v733 */
    /* JADX WARN: Type inference failed for: r1v734, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v736 */
    /* JADX WARN: Type inference failed for: r1v737, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v739 */
    /* JADX WARN: Type inference failed for: r1v740, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v742 */
    /* JADX WARN: Type inference failed for: r1v743, types: [android.widget.RadioButton] */
    /* JADX WARN: Type inference failed for: r1v772 */
    /* JADX WARN: Type inference failed for: r1v773, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v798 */
    /* JADX WARN: Type inference failed for: r1v799, types: [androidx.cardview.widget.CardView] */
    /* JADX WARN: Type inference failed for: r1v857 */
    /* JADX WARN: Type inference failed for: r1v858 */
    /* JADX WARN: Type inference failed for: r1v859 */
    /* JADX WARN: Type inference failed for: r1v860 */
    /* JADX WARN: Type inference failed for: r1v861 */
    /* JADX WARN: Type inference failed for: r1v862 */
    /* JADX WARN: Type inference failed for: r1v863 */
    /* JADX WARN: Type inference failed for: r1v864 */
    /* JADX WARN: Type inference failed for: r1v865 */
    /* JADX WARN: Type inference failed for: r1v866 */
    /* JADX WARN: Type inference failed for: r1v867 */
    /* JADX WARN: Type inference failed for: r1v868 */
    /* JADX WARN: Type inference failed for: r1v869 */
    /* JADX WARN: Type inference failed for: r1v870 */
    /* JADX WARN: Type inference failed for: r1v871 */
    /* JADX WARN: Type inference failed for: r1v872 */
    /* JADX WARN: Type inference failed for: r1v873 */
    /* JADX WARN: Type inference failed for: r1v874 */
    /* JADX WARN: Type inference failed for: r1v875 */
    /* JADX WARN: Type inference failed for: r1v876 */
    /* JADX WARN: Type inference failed for: r1v877 */
    /* JADX WARN: Type inference failed for: r1v878 */
    /* JADX WARN: Type inference failed for: r1v879 */
    /* JADX WARN: Type inference failed for: r1v880 */
    /* JADX WARN: Type inference failed for: r1v881 */
    /* JADX WARN: Type inference failed for: r1v882 */
    /* JADX WARN: Type inference failed for: r1v883 */
    /* JADX WARN: Type inference failed for: r1v884 */
    /* JADX WARN: Type inference failed for: r1v885 */
    /* JADX WARN: Type inference failed for: r1v886 */
    /* JADX WARN: Type inference failed for: r1v887 */
    /* JADX WARN: Type inference failed for: r1v888 */
    /* JADX WARN: Type inference failed for: r1v889 */
    /* JADX WARN: Type inference failed for: r1v890 */
    /* JADX WARN: Type inference failed for: r1v891 */
    /* JADX WARN: Type inference failed for: r1v892 */
    /* JADX WARN: Type inference failed for: r1v893 */
    /* JADX WARN: Type inference failed for: r1v894 */
    /* JADX WARN: Type inference failed for: r1v895 */
    /* JADX WARN: Type inference failed for: r1v896 */
    /* JADX WARN: Type inference failed for: r1v897 */
    /* JADX WARN: Type inference failed for: r1v898 */
    /* JADX WARN: Type inference failed for: r1v899 */
    public static final void setUp$lambda$2(CourseSurveyQuestionFragment this$0, View view) {
        TextInputEditText textInputEditText;
        TextInputEditText textInputEditText2;
        TextInputEditText textInputEditText3;
        TextInputEditText textInputEditText4;
        TextInputEditText textInputEditText5;
        int i;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding;
        TextView textView;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding2;
        LinearLayout linearLayout;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding3;
        LinearLayout linearLayout2;
        ArrayList<String> option;
        ArrayList<String> option2;
        ArrayList<String> option3;
        ArrayList<String> option4;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding4;
        RadioButton radioButton;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding5;
        RadioButton radioButton2;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding6;
        RadioButton radioButton3;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding7;
        RadioButton radioButton4;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding8;
        RadioButton radioButton5;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding9;
        RadioButton radioButton6;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding10;
        RadioButton radioButton7;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding11;
        RadioButton radioButton8;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding12;
        RadioButton radioButton9;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding13;
        RadioButton radioButton10;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding14;
        RadioButton radioButton11;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding15;
        RadioButton radioButton12;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding16;
        RadioButton radioButton13;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding17;
        RadioButton radioButton14;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding18;
        RadioButton radioButton15;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding19;
        RadioButton radioButton16;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding20;
        RadioButton radioButton17;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding21;
        RadioButton radioButton18;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding22;
        RadioButton radioButton19;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding23;
        RadioButton radioButton20;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding24;
        RadioButton radioButton21;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding25;
        RadioButton radioButton22;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding26;
        RadioButton radioButton23;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding27;
        RadioButton radioButton24;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding28;
        RadioButton radioButton25;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding29;
        RadioButton radioButton26;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding30;
        RadioButton radioButton27;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding31;
        RadioButton radioButton28;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding32;
        RadioButton radioButton29;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding33;
        RadioButton radioButton30;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding34;
        RadioButton radioButton31;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding35;
        RadioButton radioButton32;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding36;
        RadioButton radioButton33;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding37;
        RadioButton radioButton34;
        RadioGroup radioGroup;
        TextInputEditText textInputEditText6;
        TextInputEditText textInputEditText7;
        TextInputEditText textInputEditText8;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding38;
        TextView textView2;
        TextInputEditText textInputEditText9;
        TextInputEditText textInputEditText10;
        MaterialButton materialButton;
        ?? r1;
        LinearLayout linearLayout3;
        ?? r2;
        TextInputEditText textInputEditText11;
        TextInputEditText textInputEditText12;
        TextInputEditText textInputEditText13;
        LinearLayout linearLayout4;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding39;
        TextInputEditText textInputEditText14;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding40;
        TextView textView3;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding41;
        ?? r3;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding42;
        ?? r4;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding43;
        TextView textView4;
        LinearLayout linearLayout5;
        LinearLayout linearLayout6;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding44;
        TextInputEditText textInputEditText15;
        ?? r5;
        int i2;
        RadioButton radioButton35;
        ?? r6;
        RadioButton radioButton36;
        ?? r7;
        RadioButton radioButton37;
        ?? r8;
        RadioButton radioButton38;
        ?? r9;
        RadioButton radioButton39;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding45;
        TextView textView5;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding46;
        ?? r10;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding47;
        ?? r11;
        ArrayList<String> option5;
        ArrayList<String> option6;
        ArrayList<String> option7;
        ArrayList<String> option8;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding48;
        ?? r12;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding49;
        ?? r13;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding50;
        ?? r14;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding51;
        ?? r15;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding52;
        ?? r16;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding53;
        ?? r17;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding54;
        ?? r18;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding55;
        ?? r19;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding56;
        ?? r20;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding57;
        ?? r110;
        RadioButton radioButton40;
        RadioButton radioButton41;
        RadioButton radioButton42;
        RadioButton radioButton43;
        RadioButton radioButton44;
        RadioButton radioButton45;
        RadioButton radioButton46;
        RadioButton radioButton47;
        RadioButton radioButton48;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding58;
        ?? r21;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding59;
        ?? r22;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding60;
        ?? r23;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding61;
        ?? r24;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding62;
        ?? r25;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding63;
        ?? r26;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding64;
        ?? r27;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding65;
        ?? r28;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding66;
        ?? r111;
        RadioButton radioButton49;
        RadioButton radioButton50;
        RadioButton radioButton51;
        RadioButton radioButton52;
        RadioButton radioButton53;
        RadioButton radioButton54;
        RadioButton radioButton55;
        RadioButton radioButton56;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding67;
        ?? r29;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding68;
        ?? r30;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding69;
        ?? r31;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding70;
        ?? r32;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding71;
        ?? r33;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding72;
        ?? r34;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding73;
        ?? r35;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding74;
        ?? r112;
        RadioButton radioButton57;
        RadioButton radioButton58;
        RadioButton radioButton59;
        RadioButton radioButton60;
        RadioButton radioButton61;
        RadioButton radioButton62;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding75;
        ?? r36;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding76;
        ?? r37;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding77;
        ?? r38;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding78;
        ?? r39;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding79;
        ?? r40;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding80;
        ?? r41;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding81;
        ?? r113;
        RadioButton radioButton63;
        RadioButton radioButton64;
        RadioButton radioButton65;
        RadioButton radioButton66;
        RadioButton radioButton67;
        LinearLayout linearLayout7;
        LinearLayout linearLayout8;
        RadioGroup radioGroup2;
        ?? r42;
        TextInputEditText textInputEditText16;
        TextInputEditText textInputEditText17;
        TextInputEditText textInputEditText18;
        LinearLayout linearLayout9;
        ?? r43;
        CardView cardView;
        ArrayList<SurveyQuestion> arrayList;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding82;
        Object text;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding83;
        TextInputEditText textInputEditText19;
        TextInputEditText textInputEditText20;
        int i3;
        ArrayList<SurveyQuestion> arrayList2;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding84;
        TextView textView6;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding85;
        TextView textView7;
        String required;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding86;
        TextView textView8;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding87;
        TextView textView9;
        ArrayList<SurveyQuestion> arrayList3;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!Intrinsics.areEqual(this$0.teacherId, "")) {
            this$0.attendedOrNot.set(this$0.i, "YES");
            CourseSurveyQuestionAdapter adapter = this$0.getAdapter();
            List<String> list = this$0.surveyAnswers;
            int i4 = this$0.i;
            adapter.addItems(list, i4 + 1, this$0.mandatoryQuestions, this$0.attendedOrNot, i4 + 1);
            System.out.println((Object) "here1");
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding88 = this$0.get_binding();
            TextView textView10 = fragmentTeacherSurveyQuestionsBinding88 != null ? fragmentTeacherSurveyQuestionsBinding88.questionTv : null;
            if (textView10 != null) {
                int i5 = this$0.i + 2;
                ArrayList<SurveyQuestion> arrayList4 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList4);
                textView10.setText(i5 + RemoteSettings.FORWARD_SLASH_STRING + (arrayList4.size() - 2));
            }
            System.out.println(this$0.surveyAnswers);
            System.out.println(this$0.i);
            System.out.println((Object) "here1");
            int i6 = this$0.i;
            ArrayList<SurveyQuestion> arrayList5 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList5);
            if (i6 < arrayList5.size()) {
                int i7 = this$0.i + 1;
                this$0.i = i7;
                try {
                    if (i7 == 0) {
                        materialButton = null;
                        if (StringsKt.contains$default((CharSequence) this$0.getPreference().getBaseUrl(), (CharSequence) "mbits", false, 2, (Object) null)) {
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding89 = this$0.get_binding();
                            CardView cardView2 = fragmentTeacherSurveyQuestionsBinding89 != null ? fragmentTeacherSurveyQuestionsBinding89.mbitsLyt : null;
                            if (cardView2 != null) {
                                cardView2.setVisibility(0);
                            }
                        }
                        r43 = cardView;
                        arrayList = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList);
                        if (Intrinsics.areEqual(arrayList.get(this$0.i - 1).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                            List<String> list2 = this$0.surveyAnswers;
                            int i8 = this$0.i - 1;
                            fragmentTeacherSurveyQuestionsBinding82 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding82 != null) {
                                text = materialButton;
                            } else {
                                text = materialButton;
                            }
                            list2.set(i8, String.valueOf(text));
                            fragmentTeacherSurveyQuestionsBinding83 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding83 != null) {
                                textInputEditText19.setText(this$0.surveyAnswers.get(this$0.i));
                                Unit unit = Unit.INSTANCE;
                            }
                        } else {
                            arrayList3 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList3);
                            if (Intrinsics.areEqual(arrayList3.get(this$0.i - 1).getType(), "2")) {
                                List<String> list3 = this$0.surveyAnswers;
                                int i9 = this$0.i - 1;
                                fragmentTeacherSurveyQuestionsBinding82 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding82 != null || (textInputEditText20 = fragmentTeacherSurveyQuestionsBinding82.etDescriptive) == null) {
                                    text = materialButton;
                                } else {
                                    text = textInputEditText20.getText();
                                }
                                list3.set(i9, String.valueOf(text));
                                fragmentTeacherSurveyQuestionsBinding83 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding83 != null && (textInputEditText19 = fragmentTeacherSurveyQuestionsBinding83.etDescriptive) != null) {
                                    textInputEditText19.setText(this$0.surveyAnswers.get(this$0.i));
                                    Unit unit2 = Unit.INSTANCE;
                                }
                            }
                        }
                        System.out.println((Object) "here2");
                        System.out.println(this$0.i);
                        System.out.println(this$0.surveyAnswers);
                        System.out.println((Object) "here2");
                        ArrayList<SurveyQuestion> arrayList6 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList6);
                        required = arrayList6.get(this$0.i).getRequired();
                        Intrinsics.checkNotNull(required);
                        if (Intrinsics.areEqual(required, "true")) {
                            fragmentTeacherSurveyQuestionsBinding87 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding87 != null) {
                                textView9 = fragmentTeacherSurveyQuestionsBinding87.requiredTv;
                            } else {
                                textView9 = materialButton;
                            }
                            if (textView9 == null) {
                                textView9.setVisibility(0);
                            }
                        } else {
                            fragmentTeacherSurveyQuestionsBinding86 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding86 != null) {
                                textView8 = fragmentTeacherSurveyQuestionsBinding86.requiredTv;
                            } else {
                                textView8 = materialButton;
                            }
                            if (textView8 == null) {
                                textView8.setVisibility(8);
                            }
                        }
                        System.out.println((Object) "here3");
                        System.out.println(this$0.surveyAnswers);
                        System.out.println((Object) "here3");
                        i3 = this$0.i;
                        arrayList2 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList2);
                        if (i3 <= arrayList2.size() - 3) {
                            fragmentTeacherSurveyQuestionsBinding84 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding84 != null) {
                                textView6 = fragmentTeacherSurveyQuestionsBinding84.teacherSurveyQuestion;
                            } else {
                                textView6 = materialButton;
                            }
                            if (textView6 != null) {
                                textView6.setVisibility(0);
                            }
                            fragmentTeacherSurveyQuestionsBinding85 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding85 != null) {
                                textView7 = fragmentTeacherSurveyQuestionsBinding85.teacherSurveyQuestion;
                            } else {
                                textView7 = materialButton;
                            }
                            if (textView7 != null) {
                                ArrayList<SurveyQuestion> arrayList7 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList7);
                                String question = arrayList7.get(this$0.i).getQuestion();
                                Intrinsics.checkNotNull(question);
                                textView7.setText("Q) " + this$0.convertHtmlToString(question));
                            }
                        }
                    } else {
                        materialButton = null;
                    }
                    ArrayList<SurveyQuestion> arrayList8 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList8);
                    required = arrayList8.get(this$0.i).getRequired();
                    Intrinsics.checkNotNull(required);
                    if (Intrinsics.areEqual(required, "true")) {
                        fragmentTeacherSurveyQuestionsBinding87 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding87 != null) {
                            textView9 = fragmentTeacherSurveyQuestionsBinding87.requiredTv;
                        } else {
                            textView9 = materialButton;
                        }
                        if (textView9 == null) {
                            textView9.setVisibility(0);
                        }
                    } else {
                        fragmentTeacherSurveyQuestionsBinding86 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding86 != null) {
                            textView8 = fragmentTeacherSurveyQuestionsBinding86.requiredTv;
                        } else {
                            textView8 = materialButton;
                        }
                        if (textView8 == null) {
                            textView8.setVisibility(8);
                        }
                    }
                } catch (NullPointerException unused) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding90 = this$0.get_binding();
                    TextView textView11 = fragmentTeacherSurveyQuestionsBinding90 != null ? fragmentTeacherSurveyQuestionsBinding90.requiredTv : materialButton;
                    if (textView11 != null) {
                        textView11.setVisibility(8);
                    }
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding91 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding91 != null) {
                    cardView = fragmentTeacherSurveyQuestionsBinding91.mbitsLyt;
                } else {
                    r43 = materialButton;
                }
                if (r43 != 0) {
                    r43 = cardView;
                    r43.setVisibility(8);
                }
                r43 = cardView;
                arrayList = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList);
                if (Intrinsics.areEqual(arrayList.get(this$0.i - 1).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                    arrayList3 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList3);
                    if (Intrinsics.areEqual(arrayList3.get(this$0.i - 1).getType(), "2")) {
                        List<String> list4 = this$0.surveyAnswers;
                        int i10 = this$0.i - 1;
                        fragmentTeacherSurveyQuestionsBinding82 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding82 != null) {
                            text = materialButton;
                        } else {
                            text = materialButton;
                        }
                        list4.set(i10, String.valueOf(text));
                        fragmentTeacherSurveyQuestionsBinding83 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding83 != null) {
                            textInputEditText19.setText(this$0.surveyAnswers.get(this$0.i));
                            Unit unit3 = Unit.INSTANCE;
                        }
                    }
                } else {
                    List<String> list5 = this$0.surveyAnswers;
                    int i11 = this$0.i - 1;
                    fragmentTeacherSurveyQuestionsBinding82 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding82 != null) {
                        text = materialButton;
                    } else {
                        text = materialButton;
                    }
                    list5.set(i11, String.valueOf(text));
                    fragmentTeacherSurveyQuestionsBinding83 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding83 != null) {
                        textInputEditText19.setText(this$0.surveyAnswers.get(this$0.i));
                        Unit unit4 = Unit.INSTANCE;
                    }
                }
                System.out.println((Object) "here2");
                System.out.println(this$0.i);
                System.out.println(this$0.surveyAnswers);
                System.out.println((Object) "here2");
                System.out.println((Object) "here3");
                System.out.println(this$0.surveyAnswers);
                System.out.println((Object) "here3");
                i3 = this$0.i;
                arrayList2 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList2);
                if (i3 <= arrayList2.size() - 3) {
                    fragmentTeacherSurveyQuestionsBinding84 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding84 != null) {
                        textView6 = fragmentTeacherSurveyQuestionsBinding84.teacherSurveyQuestion;
                    } else {
                        textView6 = materialButton;
                    }
                    if (textView6 != null) {
                        textView6.setVisibility(0);
                    }
                    fragmentTeacherSurveyQuestionsBinding85 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding85 != null) {
                        textView7 = fragmentTeacherSurveyQuestionsBinding85.teacherSurveyQuestion;
                    } else {
                        textView7 = materialButton;
                    }
                    if (textView7 != null) {
                        ArrayList<SurveyQuestion> arrayList9 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList9);
                        String question2 = arrayList9.get(this$0.i).getQuestion();
                        Intrinsics.checkNotNull(question2);
                        textView7.setText("Q) " + this$0.convertHtmlToString(question2));
                    }
                }
            } else {
                materialButton = null;
            }
            System.out.println((Object) "here4");
            System.out.println(this$0.surveyAnswers);
            System.out.println((Object) "here4");
            if (this$0.i == 0) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding92 = this$0.get_binding();
                MaterialButton materialButton2 = fragmentTeacherSurveyQuestionsBinding92 != null ? fragmentTeacherSurveyQuestionsBinding92.backBtn : materialButton;
                if (materialButton2 != null) {
                    materialButton2.setVisibility(4);
                }
            } else {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding93 = this$0.get_binding();
                MaterialButton materialButton3 = fragmentTeacherSurveyQuestionsBinding93 != null ? fragmentTeacherSurveyQuestionsBinding93.backBtn : materialButton;
                if (materialButton3 != null) {
                    materialButton3.setVisibility(0);
                }
            }
            System.out.println((Object) "here5");
            System.out.println(this$0.surveyAnswers);
            System.out.println((Object) "here5");
            int i12 = this$0.i;
            ArrayList<SurveyQuestion> arrayList10 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList10);
            if (i12 > arrayList10.size() - 3) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding94 = this$0.get_binding();
                MaterialButton materialButton4 = fragmentTeacherSurveyQuestionsBinding94 != null ? fragmentTeacherSurveyQuestionsBinding94.nextBtn : materialButton;
                if (materialButton4 != null) {
                    materialButton4.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding95 = this$0.get_binding();
                MaterialButton materialButton5 = fragmentTeacherSurveyQuestionsBinding95 != null ? fragmentTeacherSurveyQuestionsBinding95.finishBtn : materialButton;
                if (materialButton5 != null) {
                    materialButton5.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding96 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding96 != null) {
                    linearLayout9 = fragmentTeacherSurveyQuestionsBinding96.finalQuestionsLyt;
                } else {
                    r42 = materialButton;
                }
                if (r42 != 0) {
                    r42 = linearLayout9;
                    r42.setVisibility(0);
                }
                r42 = linearLayout9;
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding97 = this$0.get_binding();
                TextView textView12 = fragmentTeacherSurveyQuestionsBinding97 != null ? fragmentTeacherSurveyQuestionsBinding97.questionTv : materialButton;
                if (textView12 != null) {
                    textView12.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding98 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding98 != null && (textInputEditText18 = fragmentTeacherSurveyQuestionsBinding98.etRemarks) != null) {
                    textInputEditText18.setText(this$0.remarks);
                    Unit unit5 = Unit.INSTANCE;
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding99 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding99 != null && (textInputEditText17 = fragmentTeacherSurveyQuestionsBinding99.etStrength) != null) {
                    textInputEditText17.setText(this$0.strength);
                    Unit unit6 = Unit.INSTANCE;
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding100 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding100 != null && (textInputEditText16 = fragmentTeacherSurveyQuestionsBinding100.etDescriptive) != null) {
                    textInputEditText16.setText(this$0.lastDesc);
                    Unit unit7 = Unit.INSTANCE;
                }
                this$0.flag = true;
            } else {
                int i13 = this$0.i;
                ArrayList<SurveyQuestion> arrayList11 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList11);
                if (i13 == arrayList11.size() - 3) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding101 = this$0.get_binding();
                    MaterialButton materialButton6 = fragmentTeacherSurveyQuestionsBinding101 != null ? fragmentTeacherSurveyQuestionsBinding101.nextBtn : materialButton;
                    if (materialButton6 != null) {
                        materialButton6.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding102 = this$0.get_binding();
                    MaterialButton materialButton7 = fragmentTeacherSurveyQuestionsBinding102 != null ? fragmentTeacherSurveyQuestionsBinding102.finishBtn : materialButton;
                    if (materialButton7 != null) {
                        materialButton7.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding103 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding103 != null) {
                        linearLayout4 = fragmentTeacherSurveyQuestionsBinding103.finalQuestionsLyt;
                    } else {
                        r2 = materialButton;
                    }
                    if (r2 != 0) {
                        r2 = linearLayout4;
                        r2.setVisibility(0);
                    }
                    r2 = linearLayout4;
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding104 = this$0.get_binding();
                    TextView textView13 = fragmentTeacherSurveyQuestionsBinding104 != null ? fragmentTeacherSurveyQuestionsBinding104.questionTv : materialButton;
                    if (textView13 != null) {
                        textView13.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding105 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding105 != null && (textInputEditText13 = fragmentTeacherSurveyQuestionsBinding105.etStrength) != null) {
                        textInputEditText13.setText(this$0.strength);
                        Unit unit8 = Unit.INSTANCE;
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding106 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding106 != null && (textInputEditText12 = fragmentTeacherSurveyQuestionsBinding106.etRemarks) != null) {
                        textInputEditText12.setText(this$0.remarks);
                        Unit unit9 = Unit.INSTANCE;
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding107 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding107 != null && (textInputEditText11 = fragmentTeacherSurveyQuestionsBinding107.etDescriptive) != null) {
                        textInputEditText11.setText(this$0.lastDesc);
                        Unit unit10 = Unit.INSTANCE;
                    }
                } else {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding108 = this$0.get_binding();
                    TextView textView14 = fragmentTeacherSurveyQuestionsBinding108 != null ? fragmentTeacherSurveyQuestionsBinding108.questionTv : materialButton;
                    if (textView14 != null) {
                        textView14.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding109 = this$0.get_binding();
                    MaterialButton materialButton8 = fragmentTeacherSurveyQuestionsBinding109 != null ? fragmentTeacherSurveyQuestionsBinding109.nextBtn : materialButton;
                    if (materialButton8 != null) {
                        materialButton8.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding110 = this$0.get_binding();
                    MaterialButton materialButton9 = fragmentTeacherSurveyQuestionsBinding110 != null ? fragmentTeacherSurveyQuestionsBinding110.finishBtn : materialButton;
                    if (materialButton9 != null) {
                        materialButton9.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding111 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding111 != null) {
                        linearLayout3 = fragmentTeacherSurveyQuestionsBinding111.finalQuestionsLyt;
                    } else {
                        r1 = materialButton;
                    }
                    if (r1 != 0) {
                        r1 = linearLayout3;
                        r1.setVisibility(8);
                    }
                }
            }
            r1 = linearLayout3;
            System.out.println((Object) "here6");
            System.out.println(this$0.surveyAnswers);
            System.out.println((Object) "here6");
            if (this$0.flag) {
                return;
            }
            ArrayList<SurveyQuestion> arrayList12 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList12);
            if (Intrinsics.areEqual(arrayList12.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding112 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding112 != null && (radioGroup2 = fragmentTeacherSurveyQuestionsBinding112.teacherSurveyQuestionsMultiple) != null) {
                        radioGroup2.clearCheck();
                        Unit unit11 = Unit.INSTANCE;
                    }
                } else {
                    if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "0")) {
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding113 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding113 != null) {
                            radioButton39 = fragmentTeacherSurveyQuestionsBinding113.option1;
                        } else {
                            r9 = materialButton;
                        }
                        if (r9 != 0) {
                            r9 = radioButton39;
                            i2 = 1;
                            r9.setChecked(true);
                        }
                    } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding114 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding114 != null) {
                            radioButton38 = fragmentTeacherSurveyQuestionsBinding114.option2;
                        } else {
                            r8 = materialButton;
                        }
                        if (r8 != 0) {
                            r8 = radioButton38;
                            i2 = 1;
                            r8.setChecked(true);
                        }
                    } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "2")) {
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding115 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding115 != null) {
                            radioButton37 = fragmentTeacherSurveyQuestionsBinding115.option3;
                        } else {
                            r7 = materialButton;
                        }
                        if (r7 != 0) {
                            r7 = radioButton37;
                            i2 = 1;
                            r7.setChecked(true);
                        }
                    } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), ExifInterface.GPS_MEASUREMENT_3D)) {
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding116 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding116 != null) {
                            radioButton36 = fragmentTeacherSurveyQuestionsBinding116.option4;
                        } else {
                            r6 = materialButton;
                        }
                        if (r6 != 0) {
                            r6 = radioButton36;
                            i2 = 1;
                            r6.setChecked(true);
                        }
                    } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "4")) {
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding117 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding117 != null) {
                            radioButton35 = fragmentTeacherSurveyQuestionsBinding117.option5;
                        } else {
                            r5 = materialButton;
                        }
                        if (r5 != 0) {
                            r5 = radioButton35;
                            i2 = 1;
                            r5.setChecked(true);
                        }
                    }
                    fragmentTeacherSurveyQuestionsBinding45 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding45 != null) {
                        textView5 = fragmentTeacherSurveyQuestionsBinding45.teacherSurveyQuestionNo;
                    } else {
                        textView5 = materialButton;
                    }
                    if (textView5 != null) {
                        textView5.setText("Question " + (this$0.i + i2) + " (Multiple Choice)");
                    }
                    fragmentTeacherSurveyQuestionsBinding46 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding46 != null) {
                        linearLayout8 = fragmentTeacherSurveyQuestionsBinding46.descriptiveAnswerLyt;
                    } else {
                        r10 = materialButton;
                    }
                    if (r10 != 0) {
                        r10 = linearLayout8;
                        r10.setVisibility(8);
                    }
                    r10 = linearLayout8;
                    fragmentTeacherSurveyQuestionsBinding47 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding47 != null) {
                        linearLayout7 = fragmentTeacherSurveyQuestionsBinding47.multipleAnswerLyt;
                    } else {
                        r11 = materialButton;
                    }
                    if (r11 != 0) {
                        r11 = linearLayout7;
                        r11.setVisibility(0);
                    }
                    r11 = linearLayout7;
                    ArrayList<SurveyQuestion> arrayList13 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList13);
                    option5 = arrayList13.get(this$0.i).getOption();
                    Intrinsics.checkNotNull(option5);
                    if (option5.size() == 2) {
                        fragmentTeacherSurveyQuestionsBinding75 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding75 != null) {
                            r36 = fragmentTeacherSurveyQuestionsBinding75.option1;
                        } else {
                            r36 = materialButton;
                        }
                        if (r36 != 0) {
                            r36.setVisibility(0);
                        }
                        fragmentTeacherSurveyQuestionsBinding76 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding76 != null) {
                            radioButton67 = fragmentTeacherSurveyQuestionsBinding76.option2;
                        } else {
                            r37 = materialButton;
                        }
                        if (r37 != 0) {
                            r37 = radioButton67;
                            r37.setVisibility(0);
                        }
                        r37 = radioButton67;
                        fragmentTeacherSurveyQuestionsBinding77 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding77 != null) {
                            r38 = fragmentTeacherSurveyQuestionsBinding77.option3;
                        } else {
                            r38 = materialButton;
                        }
                        if (r38 != 0) {
                            r38.setVisibility(8);
                        }
                        fragmentTeacherSurveyQuestionsBinding78 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding78 != null) {
                            radioButton66 = fragmentTeacherSurveyQuestionsBinding78.option4;
                        } else {
                            r39 = materialButton;
                        }
                        if (r39 != 0) {
                            r39 = radioButton66;
                            r39.setVisibility(8);
                        }
                        r39 = radioButton66;
                        fragmentTeacherSurveyQuestionsBinding79 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding79 != null) {
                            radioButton65 = fragmentTeacherSurveyQuestionsBinding79.option5;
                        } else {
                            r40 = materialButton;
                        }
                        if (r40 != 0) {
                            r40 = radioButton65;
                            r40.setVisibility(8);
                        }
                        r40 = radioButton65;
                        fragmentTeacherSurveyQuestionsBinding80 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding80 != null) {
                            radioButton64 = fragmentTeacherSurveyQuestionsBinding80.option1;
                        } else {
                            r41 = materialButton;
                        }
                        if (r41 != 0) {
                            r41 = radioButton64;
                            ArrayList<SurveyQuestion> arrayList14 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList14);
                            ArrayList<String> option9 = arrayList14.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option9);
                            String str = option9.get(0);
                            Intrinsics.checkNotNullExpressionValue(str, "surveyResponse!![i].option!![0]");
                            r41.setText(this$0.convertHtmlToString(str));
                        }
                        r41 = radioButton64;
                        fragmentTeacherSurveyQuestionsBinding81 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding81 != null) {
                            radioButton63 = fragmentTeacherSurveyQuestionsBinding81.option2;
                        } else {
                            r113 = materialButton;
                        }
                        if (r113 != 0) {
                            r113 = radioButton63;
                            ArrayList<SurveyQuestion> arrayList15 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList15);
                            ArrayList<String> option10 = arrayList15.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option10);
                            String str2 = option10.get(1);
                            Intrinsics.checkNotNullExpressionValue(str2, "surveyResponse!![i].option!![1]");
                            r113.setText(this$0.convertHtmlToString(str2));
                        }
                    } else {
                        ArrayList<SurveyQuestion> arrayList16 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList16);
                        option6 = arrayList16.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option6);
                        if (option6.size() == 3) {
                            fragmentTeacherSurveyQuestionsBinding67 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding67 != null) {
                                r29 = fragmentTeacherSurveyQuestionsBinding67.option1;
                            } else {
                                r29 = materialButton;
                            }
                            if (r29 != 0) {
                                r29.setVisibility(0);
                            }
                            fragmentTeacherSurveyQuestionsBinding68 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding68 != null) {
                                radioButton62 = fragmentTeacherSurveyQuestionsBinding68.option2;
                            } else {
                                r30 = materialButton;
                            }
                            if (r30 != 0) {
                                r30 = radioButton62;
                                r30.setVisibility(0);
                            }
                            r30 = radioButton62;
                            fragmentTeacherSurveyQuestionsBinding69 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding69 != null) {
                                radioButton61 = fragmentTeacherSurveyQuestionsBinding69.option3;
                            } else {
                                r31 = materialButton;
                            }
                            if (r31 != 0) {
                                r31 = radioButton61;
                                r31.setVisibility(0);
                            }
                            r31 = radioButton61;
                            fragmentTeacherSurveyQuestionsBinding70 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding70 != null) {
                                r32 = fragmentTeacherSurveyQuestionsBinding70.option4;
                            } else {
                                r32 = materialButton;
                            }
                            if (r32 != 0) {
                                r32.setVisibility(8);
                            }
                            fragmentTeacherSurveyQuestionsBinding71 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding71 != null) {
                                radioButton60 = fragmentTeacherSurveyQuestionsBinding71.option5;
                            } else {
                                r33 = materialButton;
                            }
                            if (r33 != 0) {
                                r33 = radioButton60;
                                r33.setVisibility(8);
                            }
                            r33 = radioButton60;
                            fragmentTeacherSurveyQuestionsBinding72 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding72 != null) {
                                radioButton59 = fragmentTeacherSurveyQuestionsBinding72.option1;
                            } else {
                                r34 = materialButton;
                            }
                            if (r34 != 0) {
                                r34 = radioButton59;
                                ArrayList<SurveyQuestion> arrayList17 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList17);
                                ArrayList<String> option11 = arrayList17.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option11);
                                String str3 = option11.get(0);
                                Intrinsics.checkNotNullExpressionValue(str3, "surveyResponse!![i].option!![0]");
                                r34.setText(this$0.convertHtmlToString(str3));
                            }
                            r34 = radioButton59;
                            fragmentTeacherSurveyQuestionsBinding73 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding73 != null) {
                                radioButton58 = fragmentTeacherSurveyQuestionsBinding73.option2;
                            } else {
                                r35 = materialButton;
                            }
                            if (r35 != 0) {
                                r35 = radioButton58;
                                ArrayList<SurveyQuestion> arrayList18 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList18);
                                ArrayList<String> option12 = arrayList18.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option12);
                                String str4 = option12.get(1);
                                Intrinsics.checkNotNullExpressionValue(str4, "surveyResponse!![i].option!![1]");
                                r35.setText(this$0.convertHtmlToString(str4));
                            }
                            r35 = radioButton58;
                            fragmentTeacherSurveyQuestionsBinding74 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding74 != null) {
                                radioButton57 = fragmentTeacherSurveyQuestionsBinding74.option3;
                            } else {
                                r112 = materialButton;
                            }
                            if (r112 != 0) {
                                r112 = radioButton57;
                                ArrayList<SurveyQuestion> arrayList19 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList19);
                                ArrayList<String> option13 = arrayList19.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option13);
                                String str5 = option13.get(2);
                                Intrinsics.checkNotNullExpressionValue(str5, "surveyResponse!![i].option!![2]");
                                r112.setText(this$0.convertHtmlToString(str5));
                            }
                        } else {
                            ArrayList<SurveyQuestion> arrayList20 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList20);
                            option7 = arrayList20.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option7);
                            if (option7.size() == 4) {
                                fragmentTeacherSurveyQuestionsBinding58 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding58 != null) {
                                    r21 = fragmentTeacherSurveyQuestionsBinding58.option1;
                                } else {
                                    r21 = materialButton;
                                }
                                if (r21 != 0) {
                                    r21.setVisibility(0);
                                }
                                fragmentTeacherSurveyQuestionsBinding59 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding59 != null) {
                                    radioButton56 = fragmentTeacherSurveyQuestionsBinding59.option2;
                                } else {
                                    r22 = materialButton;
                                }
                                if (r22 != 0) {
                                    r22 = radioButton56;
                                    r22.setVisibility(0);
                                }
                                r22 = radioButton56;
                                fragmentTeacherSurveyQuestionsBinding60 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding60 != null) {
                                    radioButton55 = fragmentTeacherSurveyQuestionsBinding60.option3;
                                } else {
                                    r23 = materialButton;
                                }
                                if (r23 != 0) {
                                    r23 = radioButton55;
                                    r23.setVisibility(0);
                                }
                                r23 = radioButton55;
                                fragmentTeacherSurveyQuestionsBinding61 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding61 != null) {
                                    radioButton54 = fragmentTeacherSurveyQuestionsBinding61.option4;
                                } else {
                                    r24 = materialButton;
                                }
                                if (r24 != 0) {
                                    r24 = radioButton54;
                                    r24.setVisibility(0);
                                }
                                r24 = radioButton54;
                                fragmentTeacherSurveyQuestionsBinding62 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding62 != null) {
                                    radioButton53 = fragmentTeacherSurveyQuestionsBinding62.option5;
                                } else {
                                    r25 = materialButton;
                                }
                                if (r25 != 0) {
                                    r25 = radioButton53;
                                    r25.setVisibility(8);
                                }
                                r25 = radioButton53;
                                fragmentTeacherSurveyQuestionsBinding63 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding63 != null) {
                                    radioButton52 = fragmentTeacherSurveyQuestionsBinding63.option1;
                                } else {
                                    r26 = materialButton;
                                }
                                if (r26 != 0) {
                                    r26 = radioButton52;
                                    ArrayList<SurveyQuestion> arrayList21 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList21);
                                    ArrayList<String> option14 = arrayList21.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option14);
                                    String str6 = option14.get(0);
                                    Intrinsics.checkNotNullExpressionValue(str6, "surveyResponse!![i].option!![0]");
                                    r26.setText(this$0.convertHtmlToString(str6));
                                }
                                r26 = radioButton52;
                                fragmentTeacherSurveyQuestionsBinding64 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding64 != null) {
                                    radioButton51 = fragmentTeacherSurveyQuestionsBinding64.option2;
                                } else {
                                    r27 = materialButton;
                                }
                                if (r27 != 0) {
                                    r27 = radioButton51;
                                    ArrayList<SurveyQuestion> arrayList22 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList22);
                                    ArrayList<String> option15 = arrayList22.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option15);
                                    String str7 = option15.get(1);
                                    Intrinsics.checkNotNullExpressionValue(str7, "surveyResponse!![i].option!![1]");
                                    r27.setText(this$0.convertHtmlToString(str7));
                                }
                                r27 = radioButton51;
                                fragmentTeacherSurveyQuestionsBinding65 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding65 != null) {
                                    radioButton50 = fragmentTeacherSurveyQuestionsBinding65.option3;
                                } else {
                                    r28 = materialButton;
                                }
                                if (r28 != 0) {
                                    r28 = radioButton50;
                                    ArrayList<SurveyQuestion> arrayList23 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList23);
                                    ArrayList<String> option16 = arrayList23.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option16);
                                    String str8 = option16.get(2);
                                    Intrinsics.checkNotNullExpressionValue(str8, "surveyResponse!![i].option!![2]");
                                    r28.setText(this$0.convertHtmlToString(str8));
                                }
                                r28 = radioButton50;
                                fragmentTeacherSurveyQuestionsBinding66 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding66 != null) {
                                    radioButton49 = fragmentTeacherSurveyQuestionsBinding66.option4;
                                } else {
                                    r111 = materialButton;
                                }
                                if (r111 != 0) {
                                    r111 = radioButton49;
                                    ArrayList<SurveyQuestion> arrayList24 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList24);
                                    ArrayList<String> option17 = arrayList24.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option17);
                                    String str9 = option17.get(3);
                                    Intrinsics.checkNotNullExpressionValue(str9, "surveyResponse!![i].option!![3]");
                                    r111.setText(this$0.convertHtmlToString(str9));
                                }
                            } else {
                                ArrayList<SurveyQuestion> arrayList25 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList25);
                                option8 = arrayList25.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option8);
                                if (option8.size() == 5) {
                                    fragmentTeacherSurveyQuestionsBinding48 = this$0.get_binding();
                                    if (fragmentTeacherSurveyQuestionsBinding48 != null) {
                                        r12 = fragmentTeacherSurveyQuestionsBinding48.option1;
                                    } else {
                                        r12 = materialButton;
                                    }
                                    if (r12 != 0) {
                                        r12.setVisibility(0);
                                    }
                                    fragmentTeacherSurveyQuestionsBinding49 = this$0.get_binding();
                                    if (fragmentTeacherSurveyQuestionsBinding49 != null) {
                                        radioButton48 = fragmentTeacherSurveyQuestionsBinding49.option2;
                                    } else {
                                        r13 = materialButton;
                                    }
                                    if (r13 != 0) {
                                        r13 = radioButton48;
                                        r13.setVisibility(0);
                                    }
                                    r13 = radioButton48;
                                    fragmentTeacherSurveyQuestionsBinding50 = this$0.get_binding();
                                    if (fragmentTeacherSurveyQuestionsBinding50 != null) {
                                        radioButton47 = fragmentTeacherSurveyQuestionsBinding50.option3;
                                    } else {
                                        r14 = materialButton;
                                    }
                                    if (r14 != 0) {
                                        r14 = radioButton47;
                                        r14.setVisibility(0);
                                    }
                                    r14 = radioButton47;
                                    fragmentTeacherSurveyQuestionsBinding51 = this$0.get_binding();
                                    if (fragmentTeacherSurveyQuestionsBinding51 != null) {
                                        radioButton46 = fragmentTeacherSurveyQuestionsBinding51.option4;
                                    } else {
                                        r15 = materialButton;
                                    }
                                    if (r15 != 0) {
                                        r15 = radioButton46;
                                        r15.setVisibility(0);
                                    }
                                    r15 = radioButton46;
                                    fragmentTeacherSurveyQuestionsBinding52 = this$0.get_binding();
                                    if (fragmentTeacherSurveyQuestionsBinding52 != null) {
                                        radioButton45 = fragmentTeacherSurveyQuestionsBinding52.option5;
                                    } else {
                                        r16 = materialButton;
                                    }
                                    if (r16 != 0) {
                                        r16 = radioButton45;
                                        r16.setVisibility(0);
                                    }
                                    r16 = radioButton45;
                                    fragmentTeacherSurveyQuestionsBinding53 = this$0.get_binding();
                                    if (fragmentTeacherSurveyQuestionsBinding53 != null) {
                                        radioButton44 = fragmentTeacherSurveyQuestionsBinding53.option1;
                                    } else {
                                        r17 = materialButton;
                                    }
                                    if (r17 != 0) {
                                        r17 = radioButton44;
                                        ArrayList<SurveyQuestion> arrayList26 = this$0.surveyResponse;
                                        Intrinsics.checkNotNull(arrayList26);
                                        ArrayList<String> option18 = arrayList26.get(this$0.i).getOption();
                                        Intrinsics.checkNotNull(option18);
                                        String str10 = option18.get(0);
                                        Intrinsics.checkNotNullExpressionValue(str10, "surveyResponse!![i].option!![0]");
                                        r17.setText(this$0.convertHtmlToString(str10));
                                    }
                                    r17 = radioButton44;
                                    fragmentTeacherSurveyQuestionsBinding54 = this$0.get_binding();
                                    if (fragmentTeacherSurveyQuestionsBinding54 != null) {
                                        radioButton43 = fragmentTeacherSurveyQuestionsBinding54.option2;
                                    } else {
                                        r18 = materialButton;
                                    }
                                    if (r18 != 0) {
                                        r18 = radioButton43;
                                        ArrayList<SurveyQuestion> arrayList27 = this$0.surveyResponse;
                                        Intrinsics.checkNotNull(arrayList27);
                                        ArrayList<String> option19 = arrayList27.get(this$0.i).getOption();
                                        Intrinsics.checkNotNull(option19);
                                        String str11 = option19.get(1);
                                        Intrinsics.checkNotNullExpressionValue(str11, "surveyResponse!![i].option!![1]");
                                        r18.setText(this$0.convertHtmlToString(str11));
                                    }
                                    r18 = radioButton43;
                                    fragmentTeacherSurveyQuestionsBinding55 = this$0.get_binding();
                                    if (fragmentTeacherSurveyQuestionsBinding55 != null) {
                                        radioButton42 = fragmentTeacherSurveyQuestionsBinding55.option3;
                                    } else {
                                        r19 = materialButton;
                                    }
                                    if (r19 != 0) {
                                        r19 = radioButton42;
                                        ArrayList<SurveyQuestion> arrayList28 = this$0.surveyResponse;
                                        Intrinsics.checkNotNull(arrayList28);
                                        ArrayList<String> option20 = arrayList28.get(this$0.i).getOption();
                                        Intrinsics.checkNotNull(option20);
                                        String str12 = option20.get(2);
                                        Intrinsics.checkNotNullExpressionValue(str12, "surveyResponse!![i].option!![2]");
                                        r19.setText(this$0.convertHtmlToString(str12));
                                    }
                                    r19 = radioButton42;
                                    fragmentTeacherSurveyQuestionsBinding56 = this$0.get_binding();
                                    if (fragmentTeacherSurveyQuestionsBinding56 != null) {
                                        radioButton41 = fragmentTeacherSurveyQuestionsBinding56.option4;
                                    } else {
                                        r20 = materialButton;
                                    }
                                    if (r20 != 0) {
                                        r20 = radioButton41;
                                        ArrayList<SurveyQuestion> arrayList29 = this$0.surveyResponse;
                                        Intrinsics.checkNotNull(arrayList29);
                                        ArrayList<String> option21 = arrayList29.get(this$0.i).getOption();
                                        Intrinsics.checkNotNull(option21);
                                        String str13 = option21.get(3);
                                        Intrinsics.checkNotNullExpressionValue(str13, "surveyResponse!![i].option!![3]");
                                        r20.setText(this$0.convertHtmlToString(str13));
                                    }
                                    r20 = radioButton41;
                                    fragmentTeacherSurveyQuestionsBinding57 = this$0.get_binding();
                                    if (fragmentTeacherSurveyQuestionsBinding57 != null) {
                                        radioButton40 = fragmentTeacherSurveyQuestionsBinding57.option5;
                                    } else {
                                        r110 = materialButton;
                                    }
                                    if (r110 != 0) {
                                        r110 = radioButton40;
                                        ArrayList<SurveyQuestion> arrayList30 = this$0.surveyResponse;
                                        Intrinsics.checkNotNull(arrayList30);
                                        ArrayList<String> option22 = arrayList30.get(this$0.i).getOption();
                                        Intrinsics.checkNotNull(option22);
                                        String str14 = option22.get(4);
                                        Intrinsics.checkNotNullExpressionValue(str14, "surveyResponse!![i].option!![4]");
                                        r110.setText(this$0.convertHtmlToString(str14));
                                    }
                                }
                            }
                        }
                    }
                }
                r5 = radioButton35;
                r6 = radioButton36;
                r7 = radioButton37;
                r8 = radioButton38;
                r9 = radioButton39;
                i2 = 1;
                fragmentTeacherSurveyQuestionsBinding45 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding45 != null) {
                    textView5 = fragmentTeacherSurveyQuestionsBinding45.teacherSurveyQuestionNo;
                } else {
                    textView5 = materialButton;
                }
                if (textView5 != null) {
                    textView5.setText("Question " + (this$0.i + i2) + " (Multiple Choice)");
                }
                fragmentTeacherSurveyQuestionsBinding46 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding46 != null) {
                    linearLayout8 = fragmentTeacherSurveyQuestionsBinding46.descriptiveAnswerLyt;
                } else {
                    r10 = materialButton;
                }
                if (r10 != 0) {
                    r10 = linearLayout8;
                    r10.setVisibility(8);
                }
                r10 = linearLayout8;
                fragmentTeacherSurveyQuestionsBinding47 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding47 != null) {
                    linearLayout7 = fragmentTeacherSurveyQuestionsBinding47.multipleAnswerLyt;
                } else {
                    r11 = materialButton;
                }
                if (r11 != 0) {
                    r11 = linearLayout7;
                    r11.setVisibility(0);
                }
                r11 = linearLayout7;
                ArrayList<SurveyQuestion> arrayList110 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList110);
                option5 = arrayList110.get(this$0.i).getOption();
                Intrinsics.checkNotNull(option5);
                if (option5.size() == 2) {
                    fragmentTeacherSurveyQuestionsBinding75 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding75 != null) {
                        r36 = fragmentTeacherSurveyQuestionsBinding75.option1;
                    } else {
                        r36 = materialButton;
                    }
                    if (r36 != 0) {
                        r36.setVisibility(0);
                    }
                    fragmentTeacherSurveyQuestionsBinding76 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding76 != null) {
                        radioButton67 = fragmentTeacherSurveyQuestionsBinding76.option2;
                    } else {
                        r37 = materialButton;
                    }
                    if (r37 != 0) {
                        r37 = radioButton67;
                        r37.setVisibility(0);
                    }
                    r37 = radioButton67;
                    fragmentTeacherSurveyQuestionsBinding77 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding77 != null) {
                        r38 = fragmentTeacherSurveyQuestionsBinding77.option3;
                    } else {
                        r38 = materialButton;
                    }
                    if (r38 != 0) {
                        r38.setVisibility(8);
                    }
                    fragmentTeacherSurveyQuestionsBinding78 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding78 != null) {
                        radioButton66 = fragmentTeacherSurveyQuestionsBinding78.option4;
                    } else {
                        r39 = materialButton;
                    }
                    if (r39 != 0) {
                        r39 = radioButton66;
                        r39.setVisibility(8);
                    }
                    r39 = radioButton66;
                    fragmentTeacherSurveyQuestionsBinding79 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding79 != null) {
                        radioButton65 = fragmentTeacherSurveyQuestionsBinding79.option5;
                    } else {
                        r40 = materialButton;
                    }
                    if (r40 != 0) {
                        r40 = radioButton65;
                        r40.setVisibility(8);
                    }
                    r40 = radioButton65;
                    fragmentTeacherSurveyQuestionsBinding80 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding80 != null) {
                        radioButton64 = fragmentTeacherSurveyQuestionsBinding80.option1;
                    } else {
                        r41 = materialButton;
                    }
                    if (r41 != 0) {
                        r41 = radioButton64;
                        ArrayList<SurveyQuestion> arrayList111 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList111);
                        ArrayList<String> option23 = arrayList111.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option23);
                        String str15 = option23.get(0);
                        Intrinsics.checkNotNullExpressionValue(str15, "surveyResponse!![i].option!![0]");
                        r41.setText(this$0.convertHtmlToString(str15));
                    }
                    r41 = radioButton64;
                    fragmentTeacherSurveyQuestionsBinding81 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding81 != null) {
                        radioButton63 = fragmentTeacherSurveyQuestionsBinding81.option2;
                    } else {
                        r113 = materialButton;
                    }
                    if (r113 != 0) {
                        r113 = radioButton63;
                        ArrayList<SurveyQuestion> arrayList112 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList112);
                        ArrayList<String> option110 = arrayList112.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option110);
                        String str16 = option110.get(1);
                        Intrinsics.checkNotNullExpressionValue(str16, "surveyResponse!![i].option!![1]");
                        r113.setText(this$0.convertHtmlToString(str16));
                    }
                } else {
                    ArrayList<SurveyQuestion> arrayList113 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList113);
                    option6 = arrayList113.get(this$0.i).getOption();
                    Intrinsics.checkNotNull(option6);
                    if (option6.size() == 3) {
                        fragmentTeacherSurveyQuestionsBinding67 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding67 != null) {
                            r29 = fragmentTeacherSurveyQuestionsBinding67.option1;
                        } else {
                            r29 = materialButton;
                        }
                        if (r29 != 0) {
                            r29.setVisibility(0);
                        }
                        fragmentTeacherSurveyQuestionsBinding68 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding68 != null) {
                            radioButton62 = fragmentTeacherSurveyQuestionsBinding68.option2;
                        } else {
                            r30 = materialButton;
                        }
                        if (r30 != 0) {
                            r30 = radioButton62;
                            r30.setVisibility(0);
                        }
                        r30 = radioButton62;
                        fragmentTeacherSurveyQuestionsBinding69 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding69 != null) {
                            radioButton61 = fragmentTeacherSurveyQuestionsBinding69.option3;
                        } else {
                            r31 = materialButton;
                        }
                        if (r31 != 0) {
                            r31 = radioButton61;
                            r31.setVisibility(0);
                        }
                        r31 = radioButton61;
                        fragmentTeacherSurveyQuestionsBinding70 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding70 != null) {
                            r32 = fragmentTeacherSurveyQuestionsBinding70.option4;
                        } else {
                            r32 = materialButton;
                        }
                        if (r32 != 0) {
                            r32.setVisibility(8);
                        }
                        fragmentTeacherSurveyQuestionsBinding71 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding71 != null) {
                            radioButton60 = fragmentTeacherSurveyQuestionsBinding71.option5;
                        } else {
                            r33 = materialButton;
                        }
                        if (r33 != 0) {
                            r33 = radioButton60;
                            r33.setVisibility(8);
                        }
                        r33 = radioButton60;
                        fragmentTeacherSurveyQuestionsBinding72 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding72 != null) {
                            radioButton59 = fragmentTeacherSurveyQuestionsBinding72.option1;
                        } else {
                            r34 = materialButton;
                        }
                        if (r34 != 0) {
                            r34 = radioButton59;
                            ArrayList<SurveyQuestion> arrayList114 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList114);
                            ArrayList<String> option111 = arrayList114.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option111);
                            String str17 = option111.get(0);
                            Intrinsics.checkNotNullExpressionValue(str17, "surveyResponse!![i].option!![0]");
                            r34.setText(this$0.convertHtmlToString(str17));
                        }
                        r34 = radioButton59;
                        fragmentTeacherSurveyQuestionsBinding73 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding73 != null) {
                            radioButton58 = fragmentTeacherSurveyQuestionsBinding73.option2;
                        } else {
                            r35 = materialButton;
                        }
                        if (r35 != 0) {
                            r35 = radioButton58;
                            ArrayList<SurveyQuestion> arrayList115 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList115);
                            ArrayList<String> option112 = arrayList115.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option112);
                            String str18 = option112.get(1);
                            Intrinsics.checkNotNullExpressionValue(str18, "surveyResponse!![i].option!![1]");
                            r35.setText(this$0.convertHtmlToString(str18));
                        }
                        r35 = radioButton58;
                        fragmentTeacherSurveyQuestionsBinding74 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding74 != null) {
                            radioButton57 = fragmentTeacherSurveyQuestionsBinding74.option3;
                        } else {
                            r112 = materialButton;
                        }
                        if (r112 != 0) {
                            r112 = radioButton57;
                            ArrayList<SurveyQuestion> arrayList116 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList116);
                            ArrayList<String> option113 = arrayList116.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option113);
                            String str19 = option113.get(2);
                            Intrinsics.checkNotNullExpressionValue(str19, "surveyResponse!![i].option!![2]");
                            r112.setText(this$0.convertHtmlToString(str19));
                        }
                    } else {
                        ArrayList<SurveyQuestion> arrayList210 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList210);
                        option7 = arrayList210.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option7);
                        if (option7.size() == 4) {
                            fragmentTeacherSurveyQuestionsBinding58 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding58 != null) {
                                r21 = fragmentTeacherSurveyQuestionsBinding58.option1;
                            } else {
                                r21 = materialButton;
                            }
                            if (r21 != 0) {
                                r21.setVisibility(0);
                            }
                            fragmentTeacherSurveyQuestionsBinding59 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding59 != null) {
                                radioButton56 = fragmentTeacherSurveyQuestionsBinding59.option2;
                            } else {
                                r22 = materialButton;
                            }
                            if (r22 != 0) {
                                r22 = radioButton56;
                                r22.setVisibility(0);
                            }
                            r22 = radioButton56;
                            fragmentTeacherSurveyQuestionsBinding60 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding60 != null) {
                                radioButton55 = fragmentTeacherSurveyQuestionsBinding60.option3;
                            } else {
                                r23 = materialButton;
                            }
                            if (r23 != 0) {
                                r23 = radioButton55;
                                r23.setVisibility(0);
                            }
                            r23 = radioButton55;
                            fragmentTeacherSurveyQuestionsBinding61 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding61 != null) {
                                radioButton54 = fragmentTeacherSurveyQuestionsBinding61.option4;
                            } else {
                                r24 = materialButton;
                            }
                            if (r24 != 0) {
                                r24 = radioButton54;
                                r24.setVisibility(0);
                            }
                            r24 = radioButton54;
                            fragmentTeacherSurveyQuestionsBinding62 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding62 != null) {
                                radioButton53 = fragmentTeacherSurveyQuestionsBinding62.option5;
                            } else {
                                r25 = materialButton;
                            }
                            if (r25 != 0) {
                                r25 = radioButton53;
                                r25.setVisibility(8);
                            }
                            r25 = radioButton53;
                            fragmentTeacherSurveyQuestionsBinding63 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding63 != null) {
                                radioButton52 = fragmentTeacherSurveyQuestionsBinding63.option1;
                            } else {
                                r26 = materialButton;
                            }
                            if (r26 != 0) {
                                r26 = radioButton52;
                                ArrayList<SurveyQuestion> arrayList211 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList211);
                                ArrayList<String> option114 = arrayList211.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option114);
                                String str20 = option114.get(0);
                                Intrinsics.checkNotNullExpressionValue(str20, "surveyResponse!![i].option!![0]");
                                r26.setText(this$0.convertHtmlToString(str20));
                            }
                            r26 = radioButton52;
                            fragmentTeacherSurveyQuestionsBinding64 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding64 != null) {
                                radioButton51 = fragmentTeacherSurveyQuestionsBinding64.option2;
                            } else {
                                r27 = materialButton;
                            }
                            if (r27 != 0) {
                                r27 = radioButton51;
                                ArrayList<SurveyQuestion> arrayList212 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList212);
                                ArrayList<String> option115 = arrayList212.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option115);
                                String str21 = option115.get(1);
                                Intrinsics.checkNotNullExpressionValue(str21, "surveyResponse!![i].option!![1]");
                                r27.setText(this$0.convertHtmlToString(str21));
                            }
                            r27 = radioButton51;
                            fragmentTeacherSurveyQuestionsBinding65 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding65 != null) {
                                radioButton50 = fragmentTeacherSurveyQuestionsBinding65.option3;
                            } else {
                                r28 = materialButton;
                            }
                            if (r28 != 0) {
                                r28 = radioButton50;
                                ArrayList<SurveyQuestion> arrayList213 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList213);
                                ArrayList<String> option116 = arrayList213.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option116);
                                String str22 = option116.get(2);
                                Intrinsics.checkNotNullExpressionValue(str22, "surveyResponse!![i].option!![2]");
                                r28.setText(this$0.convertHtmlToString(str22));
                            }
                            r28 = radioButton50;
                            fragmentTeacherSurveyQuestionsBinding66 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding66 != null) {
                                radioButton49 = fragmentTeacherSurveyQuestionsBinding66.option4;
                            } else {
                                r111 = materialButton;
                            }
                            if (r111 != 0) {
                                r111 = radioButton49;
                                ArrayList<SurveyQuestion> arrayList214 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList214);
                                ArrayList<String> option117 = arrayList214.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option117);
                                String str23 = option117.get(3);
                                Intrinsics.checkNotNullExpressionValue(str23, "surveyResponse!![i].option!![3]");
                                r111.setText(this$0.convertHtmlToString(str23));
                            }
                        } else {
                            ArrayList<SurveyQuestion> arrayList215 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList215);
                            option8 = arrayList215.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option8);
                            if (option8.size() == 5) {
                                fragmentTeacherSurveyQuestionsBinding48 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding48 != null) {
                                    r12 = fragmentTeacherSurveyQuestionsBinding48.option1;
                                } else {
                                    r12 = materialButton;
                                }
                                if (r12 != 0) {
                                    r12.setVisibility(0);
                                }
                                fragmentTeacherSurveyQuestionsBinding49 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding49 != null) {
                                    radioButton48 = fragmentTeacherSurveyQuestionsBinding49.option2;
                                } else {
                                    r13 = materialButton;
                                }
                                if (r13 != 0) {
                                    r13 = radioButton48;
                                    r13.setVisibility(0);
                                }
                                r13 = radioButton48;
                                fragmentTeacherSurveyQuestionsBinding50 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding50 != null) {
                                    radioButton47 = fragmentTeacherSurveyQuestionsBinding50.option3;
                                } else {
                                    r14 = materialButton;
                                }
                                if (r14 != 0) {
                                    r14 = radioButton47;
                                    r14.setVisibility(0);
                                }
                                r14 = radioButton47;
                                fragmentTeacherSurveyQuestionsBinding51 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding51 != null) {
                                    radioButton46 = fragmentTeacherSurveyQuestionsBinding51.option4;
                                } else {
                                    r15 = materialButton;
                                }
                                if (r15 != 0) {
                                    r15 = radioButton46;
                                    r15.setVisibility(0);
                                }
                                r15 = radioButton46;
                                fragmentTeacherSurveyQuestionsBinding52 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding52 != null) {
                                    radioButton45 = fragmentTeacherSurveyQuestionsBinding52.option5;
                                } else {
                                    r16 = materialButton;
                                }
                                if (r16 != 0) {
                                    r16 = radioButton45;
                                    r16.setVisibility(0);
                                }
                                r16 = radioButton45;
                                fragmentTeacherSurveyQuestionsBinding53 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding53 != null) {
                                    radioButton44 = fragmentTeacherSurveyQuestionsBinding53.option1;
                                } else {
                                    r17 = materialButton;
                                }
                                if (r17 != 0) {
                                    r17 = radioButton44;
                                    ArrayList<SurveyQuestion> arrayList216 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList216);
                                    ArrayList<String> option118 = arrayList216.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option118);
                                    String str110 = option118.get(0);
                                    Intrinsics.checkNotNullExpressionValue(str110, "surveyResponse!![i].option!![0]");
                                    r17.setText(this$0.convertHtmlToString(str110));
                                }
                                r17 = radioButton44;
                                fragmentTeacherSurveyQuestionsBinding54 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding54 != null) {
                                    radioButton43 = fragmentTeacherSurveyQuestionsBinding54.option2;
                                } else {
                                    r18 = materialButton;
                                }
                                if (r18 != 0) {
                                    r18 = radioButton43;
                                    ArrayList<SurveyQuestion> arrayList217 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList217);
                                    ArrayList<String> option119 = arrayList217.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option119);
                                    String str111 = option119.get(1);
                                    Intrinsics.checkNotNullExpressionValue(str111, "surveyResponse!![i].option!![1]");
                                    r18.setText(this$0.convertHtmlToString(str111));
                                }
                                r18 = radioButton43;
                                fragmentTeacherSurveyQuestionsBinding55 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding55 != null) {
                                    radioButton42 = fragmentTeacherSurveyQuestionsBinding55.option3;
                                } else {
                                    r19 = materialButton;
                                }
                                if (r19 != 0) {
                                    r19 = radioButton42;
                                    ArrayList<SurveyQuestion> arrayList218 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList218);
                                    ArrayList<String> option24 = arrayList218.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option24);
                                    String str112 = option24.get(2);
                                    Intrinsics.checkNotNullExpressionValue(str112, "surveyResponse!![i].option!![2]");
                                    r19.setText(this$0.convertHtmlToString(str112));
                                }
                                r19 = radioButton42;
                                fragmentTeacherSurveyQuestionsBinding56 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding56 != null) {
                                    radioButton41 = fragmentTeacherSurveyQuestionsBinding56.option4;
                                } else {
                                    r20 = materialButton;
                                }
                                if (r20 != 0) {
                                    r20 = radioButton41;
                                    ArrayList<SurveyQuestion> arrayList219 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList219);
                                    ArrayList<String> option25 = arrayList219.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option25);
                                    String str113 = option25.get(3);
                                    Intrinsics.checkNotNullExpressionValue(str113, "surveyResponse!![i].option!![3]");
                                    r20.setText(this$0.convertHtmlToString(str113));
                                }
                                r20 = radioButton41;
                                fragmentTeacherSurveyQuestionsBinding57 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding57 != null) {
                                    radioButton40 = fragmentTeacherSurveyQuestionsBinding57.option5;
                                } else {
                                    r110 = materialButton;
                                }
                                if (r110 != 0) {
                                    r110 = radioButton40;
                                    ArrayList<SurveyQuestion> arrayList31 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList31);
                                    ArrayList<String> option26 = arrayList31.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option26);
                                    String str114 = option26.get(4);
                                    Intrinsics.checkNotNullExpressionValue(str114, "surveyResponse!![i].option!![4]");
                                    r110.setText(this$0.convertHtmlToString(str114));
                                }
                            }
                        }
                    }
                }
            } else {
                ArrayList<SurveyQuestion> arrayList32 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList32);
                if (Intrinsics.areEqual(arrayList32.get(this$0.i).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                    if (!Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "")) {
                        fragmentTeacherSurveyQuestionsBinding44 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding44 != null) {
                            textInputEditText15.setText(this$0.surveyAnswers.get(this$0.i));
                            Unit unit12 = Unit.INSTANCE;
                        }
                    } else {
                        fragmentTeacherSurveyQuestionsBinding39 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding39 != null) {
                            textInputEditText14.setText("");
                            Unit unit13 = Unit.INSTANCE;
                        }
                    }
                    fragmentTeacherSurveyQuestionsBinding40 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding40 != null) {
                        textView3 = fragmentTeacherSurveyQuestionsBinding40.teacherSurveyQuestionNo;
                    } else {
                        textView3 = materialButton;
                    }
                    if (textView3 != null) {
                        textView3.setText("Question " + (this$0.i + 1) + " (Descriptive)");
                    }
                    fragmentTeacherSurveyQuestionsBinding41 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding41 != null) {
                        linearLayout6 = fragmentTeacherSurveyQuestionsBinding41.descriptiveAnswerLyt;
                    } else {
                        r3 = materialButton;
                    }
                    if (r3 != 0) {
                        r3 = linearLayout6;
                        r3.setVisibility(0);
                    }
                    r3 = linearLayout6;
                    fragmentTeacherSurveyQuestionsBinding42 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding42 != null) {
                        linearLayout5 = fragmentTeacherSurveyQuestionsBinding42.multipleAnswerLyt;
                    } else {
                        r4 = materialButton;
                    }
                    if (r4 != 0) {
                        r4 = linearLayout5;
                        r4.setVisibility(8);
                    }
                    r4 = linearLayout5;
                    fragmentTeacherSurveyQuestionsBinding43 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding43 != null) {
                        textView4 = fragmentTeacherSurveyQuestionsBinding43.teacherSurveyQuestion;
                    } else {
                        textView4 = materialButton;
                    }
                    if (textView4 != null) {
                        ArrayList<SurveyQuestion> arrayList33 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList33);
                        String question3 = arrayList33.get(this$0.i).getQuestion();
                        Intrinsics.checkNotNull(question3);
                        textView4.setText("Q ) " + this$0.convertHtmlToString(question3));
                    }
                } else {
                    ArrayList<SurveyQuestion> arrayList34 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList34);
                    if (Intrinsics.areEqual(arrayList34.get(this$0.i).getType(), "2")) {
                        if (!Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "")) {
                            fragmentTeacherSurveyQuestionsBinding44 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding44 != null && (textInputEditText15 = fragmentTeacherSurveyQuestionsBinding44.etDescriptive) != null) {
                                textInputEditText15.setText(this$0.surveyAnswers.get(this$0.i));
                                Unit unit14 = Unit.INSTANCE;
                            }
                        } else {
                            fragmentTeacherSurveyQuestionsBinding39 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding39 != null && (textInputEditText14 = fragmentTeacherSurveyQuestionsBinding39.etDescriptive) != null) {
                                textInputEditText14.setText("");
                                Unit unit15 = Unit.INSTANCE;
                            }
                        }
                        fragmentTeacherSurveyQuestionsBinding40 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding40 != null) {
                            textView3 = fragmentTeacherSurveyQuestionsBinding40.teacherSurveyQuestionNo;
                        } else {
                            textView3 = materialButton;
                        }
                        if (textView3 != null) {
                            textView3.setText("Question " + (this$0.i + 1) + " (Descriptive)");
                        }
                        fragmentTeacherSurveyQuestionsBinding41 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding41 != null) {
                            linearLayout6 = fragmentTeacherSurveyQuestionsBinding41.descriptiveAnswerLyt;
                        } else {
                            r3 = materialButton;
                        }
                        if (r3 != 0) {
                            r3 = linearLayout6;
                            r3.setVisibility(0);
                        }
                        r3 = linearLayout6;
                        fragmentTeacherSurveyQuestionsBinding42 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding42 != null) {
                            linearLayout5 = fragmentTeacherSurveyQuestionsBinding42.multipleAnswerLyt;
                        } else {
                            r4 = materialButton;
                        }
                        if (r4 != 0) {
                            r4 = linearLayout5;
                            r4.setVisibility(8);
                        }
                        r4 = linearLayout5;
                        fragmentTeacherSurveyQuestionsBinding43 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding43 != null) {
                            textView4 = fragmentTeacherSurveyQuestionsBinding43.teacherSurveyQuestion;
                        } else {
                            textView4 = materialButton;
                        }
                        if (textView4 != null) {
                            ArrayList<SurveyQuestion> arrayList35 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList35);
                            String question4 = arrayList35.get(this$0.i).getQuestion();
                            Intrinsics.checkNotNull(question4);
                            textView4.setText("Q ) " + this$0.convertHtmlToString(question4));
                        }
                    }
                }
            }
            r110 = radioButton40;
            r111 = radioButton49;
            r112 = radioButton57;
            r113 = radioButton63;
            System.out.println((Object) "here8");
            System.out.println(this$0.surveyAnswers);
            System.out.println((Object) "here8");
            return;
        }
        this$0.attendedOrNot.set(this$0.i, "YES");
        CourseSurveyQuestionAdapter adapter2 = this$0.getAdapter();
        List<String> list6 = this$0.surveyAnswers;
        int i14 = this$0.i;
        adapter2.addItems(list6, i14 + 1, this$0.mandatoryQuestions, this$0.attendedOrNot, i14 + 1);
        System.out.println((Object) "here1");
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding118 = this$0.get_binding();
        TextView textView15 = fragmentTeacherSurveyQuestionsBinding118 != null ? fragmentTeacherSurveyQuestionsBinding118.questionTv : null;
        if (textView15 != null) {
            int i15 = this$0.i + 2;
            ArrayList<SurveyQuestion> arrayList36 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList36);
            textView15.setText(i15 + RemoteSettings.FORWARD_SLASH_STRING + (arrayList36.size() - 1));
        }
        System.out.println(this$0.surveyAnswers);
        System.out.println(this$0.i);
        System.out.println((Object) "here1");
        int i16 = this$0.i;
        ArrayList<SurveyQuestion> arrayList37 = this$0.surveyResponse;
        Intrinsics.checkNotNull(arrayList37);
        if (i16 < arrayList37.size()) {
            this$0.i++;
            ArrayList<SurveyQuestion> arrayList38 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList38);
            if (Intrinsics.areEqual(arrayList38.get(this$0.i - 1).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                List<String> list7 = this$0.surveyAnswers;
                int i17 = this$0.i - 1;
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding119 = this$0.get_binding();
                list7.set(i17, String.valueOf((fragmentTeacherSurveyQuestionsBinding119 == null || (textInputEditText10 = fragmentTeacherSurveyQuestionsBinding119.etDescriptive) == null) ? null : textInputEditText10.getText()));
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding120 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding120 != null && (textInputEditText9 = fragmentTeacherSurveyQuestionsBinding120.etDescriptive) != null) {
                    textInputEditText9.setText(this$0.surveyAnswers.get(this$0.i));
                    Unit unit16 = Unit.INSTANCE;
                }
            }
            System.out.println((Object) "here2");
            System.out.println(this$0.i);
            System.out.println(this$0.surveyAnswers);
            System.out.println((Object) "here2");
            try {
                ArrayList<SurveyQuestion> arrayList39 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList39);
                String required2 = arrayList39.get(this$0.i).getRequired();
                Intrinsics.checkNotNull(required2);
                if (Intrinsics.areEqual(required2, "true")) {
                    ArrayList<SurveyQuestion> arrayList40 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList40);
                    String type = arrayList40.get(this$0.i).getType();
                    Intrinsics.checkNotNull(type);
                    if (!Intrinsics.areEqual(type, ExifInterface.GPS_MEASUREMENT_3D)) {
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding121 = this$0.get_binding();
                        TextView textView16 = fragmentTeacherSurveyQuestionsBinding121 != null ? fragmentTeacherSurveyQuestionsBinding121.requiredTv : null;
                        if (textView16 != null) {
                            textView16.setVisibility(0);
                        }
                    } else {
                        fragmentTeacherSurveyQuestionsBinding38 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding38 != null) {
                            textView2 = fragmentTeacherSurveyQuestionsBinding38.requiredTv;
                        } else {
                            textView2 = null;
                        }
                        if (textView2 == null) {
                            textView2.setVisibility(8);
                        }
                    }
                } else {
                    fragmentTeacherSurveyQuestionsBinding38 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding38 != null) {
                        textView2 = fragmentTeacherSurveyQuestionsBinding38.requiredTv;
                    } else {
                        textView2 = null;
                    }
                    if (textView2 == null) {
                        textView2.setVisibility(8);
                    }
                }
            } catch (NullPointerException unused2) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding122 = this$0.get_binding();
                TextView textView17 = fragmentTeacherSurveyQuestionsBinding122 != null ? fragmentTeacherSurveyQuestionsBinding122.requiredTv : null;
                if (textView17 != null) {
                    textView17.setVisibility(8);
                }
            }
            System.out.println((Object) "here3");
            System.out.println(this$0.surveyAnswers);
            System.out.println((Object) "here3");
            int i18 = this$0.i;
            ArrayList<SurveyQuestion> arrayList41 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList41);
            if (i18 <= arrayList41.size() - 2) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding123 = this$0.get_binding();
                TextView textView18 = fragmentTeacherSurveyQuestionsBinding123 != null ? fragmentTeacherSurveyQuestionsBinding123.teacherSurveyQuestion : null;
                if (textView18 != null) {
                    textView18.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding124 = this$0.get_binding();
                TextView textView19 = fragmentTeacherSurveyQuestionsBinding124 != null ? fragmentTeacherSurveyQuestionsBinding124.teacherSurveyQuestion : null;
                if (textView19 != null) {
                    ArrayList<SurveyQuestion> arrayList42 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList42);
                    String question5 = arrayList42.get(this$0.i).getQuestion();
                    Intrinsics.checkNotNull(question5);
                    textView19.setText("Q) " + this$0.convertHtmlToString(question5));
                }
            }
        }
        System.out.println((Object) "here4");
        System.out.println(this$0.surveyAnswers);
        System.out.println((Object) "here4");
        if (this$0.i == 0) {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding125 = this$0.get_binding();
            MaterialButton materialButton10 = fragmentTeacherSurveyQuestionsBinding125 != null ? fragmentTeacherSurveyQuestionsBinding125.backBtn : null;
            if (materialButton10 != null) {
                materialButton10.setVisibility(4);
            }
        } else {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding126 = this$0.get_binding();
            MaterialButton materialButton11 = fragmentTeacherSurveyQuestionsBinding126 != null ? fragmentTeacherSurveyQuestionsBinding126.backBtn : null;
            if (materialButton11 != null) {
                materialButton11.setVisibility(0);
            }
        }
        System.out.println((Object) "here5");
        System.out.println(this$0.surveyAnswers);
        System.out.println((Object) "here5");
        int i19 = this$0.i;
        ArrayList<SurveyQuestion> arrayList43 = this$0.surveyResponse;
        Intrinsics.checkNotNull(arrayList43);
        if (i19 > arrayList43.size() - 2) {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding127 = this$0.get_binding();
            MaterialButton materialButton12 = fragmentTeacherSurveyQuestionsBinding127 != null ? fragmentTeacherSurveyQuestionsBinding127.nextBtn : null;
            if (materialButton12 != null) {
                materialButton12.setVisibility(8);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding128 = this$0.get_binding();
            MaterialButton materialButton13 = fragmentTeacherSurveyQuestionsBinding128 != null ? fragmentTeacherSurveyQuestionsBinding128.finishBtn : null;
            if (materialButton13 != null) {
                materialButton13.setVisibility(0);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding129 = this$0.get_binding();
            LinearLayout linearLayout10 = fragmentTeacherSurveyQuestionsBinding129 != null ? fragmentTeacherSurveyQuestionsBinding129.finalQuestionsLyt : null;
            if (linearLayout10 != null) {
                linearLayout10.setVisibility(0);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding130 = this$0.get_binding();
            TextView textView20 = fragmentTeacherSurveyQuestionsBinding130 != null ? fragmentTeacherSurveyQuestionsBinding130.questionTv : null;
            if (textView20 != null) {
                textView20.setVisibility(8);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding131 = this$0.get_binding();
            if (fragmentTeacherSurveyQuestionsBinding131 != null && (textInputEditText8 = fragmentTeacherSurveyQuestionsBinding131.etRemarks) != null) {
                textInputEditText8.setText(this$0.remarks);
                Unit unit17 = Unit.INSTANCE;
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding132 = this$0.get_binding();
            if (fragmentTeacherSurveyQuestionsBinding132 != null && (textInputEditText7 = fragmentTeacherSurveyQuestionsBinding132.etStrength) != null) {
                textInputEditText7.setText(this$0.strength);
                Unit unit18 = Unit.INSTANCE;
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding133 = this$0.get_binding();
            if (fragmentTeacherSurveyQuestionsBinding133 != null && (textInputEditText6 = fragmentTeacherSurveyQuestionsBinding133.etDescriptive) != null) {
                textInputEditText6.setText(this$0.lastDesc);
                Unit unit19 = Unit.INSTANCE;
            }
            this$0.flag = true;
        } else {
            int i20 = this$0.i;
            ArrayList<SurveyQuestion> arrayList44 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList44);
            if (i20 == arrayList44.size() - 2) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding134 = this$0.get_binding();
                MaterialButton materialButton14 = fragmentTeacherSurveyQuestionsBinding134 != null ? fragmentTeacherSurveyQuestionsBinding134.nextBtn : null;
                if (materialButton14 != null) {
                    materialButton14.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding135 = this$0.get_binding();
                MaterialButton materialButton15 = fragmentTeacherSurveyQuestionsBinding135 != null ? fragmentTeacherSurveyQuestionsBinding135.finishBtn : null;
                if (materialButton15 != null) {
                    materialButton15.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding136 = this$0.get_binding();
                LinearLayout linearLayout11 = fragmentTeacherSurveyQuestionsBinding136 != null ? fragmentTeacherSurveyQuestionsBinding136.finalQuestionsLyt : null;
                if (linearLayout11 != null) {
                    linearLayout11.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding137 = this$0.get_binding();
                TextView textView21 = fragmentTeacherSurveyQuestionsBinding137 != null ? fragmentTeacherSurveyQuestionsBinding137.questionTv : null;
                if (textView21 != null) {
                    textView21.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding138 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding138 != null && (textInputEditText3 = fragmentTeacherSurveyQuestionsBinding138.etStrength) != null) {
                    textInputEditText3.setText(this$0.strength);
                    Unit unit20 = Unit.INSTANCE;
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding139 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding139 != null && (textInputEditText2 = fragmentTeacherSurveyQuestionsBinding139.etRemarks) != null) {
                    textInputEditText2.setText(this$0.remarks);
                    Unit unit21 = Unit.INSTANCE;
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding140 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding140 != null && (textInputEditText = fragmentTeacherSurveyQuestionsBinding140.etDescriptive) != null) {
                    textInputEditText.setText(this$0.lastDesc);
                    Unit unit22 = Unit.INSTANCE;
                }
            } else {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding141 = this$0.get_binding();
                TextView textView22 = fragmentTeacherSurveyQuestionsBinding141 != null ? fragmentTeacherSurveyQuestionsBinding141.questionTv : null;
                if (textView22 != null) {
                    textView22.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding142 = this$0.get_binding();
                MaterialButton materialButton16 = fragmentTeacherSurveyQuestionsBinding142 != null ? fragmentTeacherSurveyQuestionsBinding142.nextBtn : null;
                if (materialButton16 != null) {
                    materialButton16.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding143 = this$0.get_binding();
                MaterialButton materialButton17 = fragmentTeacherSurveyQuestionsBinding143 != null ? fragmentTeacherSurveyQuestionsBinding143.finishBtn : null;
                if (materialButton17 != null) {
                    materialButton17.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding144 = this$0.get_binding();
                LinearLayout linearLayout12 = fragmentTeacherSurveyQuestionsBinding144 != null ? fragmentTeacherSurveyQuestionsBinding144.finalQuestionsLyt : null;
                if (linearLayout12 != null) {
                    linearLayout12.setVisibility(8);
                }
            }
        }
        System.out.println((Object) "here6");
        System.out.println(this$0.surveyAnswers);
        System.out.println((Object) "here6");
        if (this$0.flag) {
            return;
        }
        ArrayList<SurveyQuestion> arrayList45 = this$0.surveyResponse;
        Intrinsics.checkNotNull(arrayList45);
        if (Intrinsics.areEqual(arrayList45.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
            if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "")) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding145 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding145 != null && (radioGroup = fragmentTeacherSurveyQuestionsBinding145.teacherSurveyQuestionsMultiple) != null) {
                    radioGroup.clearCheck();
                    Unit unit23 = Unit.INSTANCE;
                }
            } else {
                if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "0")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding146 = this$0.get_binding();
                    RadioButton radioButton68 = fragmentTeacherSurveyQuestionsBinding146 != null ? fragmentTeacherSurveyQuestionsBinding146.option1 : null;
                    if (radioButton68 != null) {
                        i = 1;
                        radioButton68.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding147 = this$0.get_binding();
                    RadioButton radioButton69 = fragmentTeacherSurveyQuestionsBinding147 != null ? fragmentTeacherSurveyQuestionsBinding147.option2 : null;
                    if (radioButton69 != null) {
                        i = 1;
                        radioButton69.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "2")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding148 = this$0.get_binding();
                    RadioButton radioButton70 = fragmentTeacherSurveyQuestionsBinding148 != null ? fragmentTeacherSurveyQuestionsBinding148.option3 : null;
                    if (radioButton70 != null) {
                        i = 1;
                        radioButton70.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), ExifInterface.GPS_MEASUREMENT_3D)) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding149 = this$0.get_binding();
                    RadioButton radioButton71 = fragmentTeacherSurveyQuestionsBinding149 != null ? fragmentTeacherSurveyQuestionsBinding149.option4 : null;
                    if (radioButton71 != null) {
                        i = 1;
                        radioButton71.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "4")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding150 = this$0.get_binding();
                    RadioButton radioButton72 = fragmentTeacherSurveyQuestionsBinding150 != null ? fragmentTeacherSurveyQuestionsBinding150.option5 : null;
                    if (radioButton72 != null) {
                        i = 1;
                        radioButton72.setChecked(true);
                    }
                }
                fragmentTeacherSurveyQuestionsBinding = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding != null) {
                    textView = fragmentTeacherSurveyQuestionsBinding.teacherSurveyQuestionNo;
                } else {
                    textView = null;
                }
                if (textView != null) {
                    textView.setText("Question " + (this$0.i + i) + " (Multiple Choice)");
                }
                fragmentTeacherSurveyQuestionsBinding2 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding2 != null) {
                    linearLayout = fragmentTeacherSurveyQuestionsBinding2.descriptiveAnswerLyt;
                } else {
                    linearLayout = null;
                }
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                fragmentTeacherSurveyQuestionsBinding3 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding3 != null) {
                    linearLayout2 = fragmentTeacherSurveyQuestionsBinding3.multipleAnswerLyt;
                } else {
                    linearLayout2 = null;
                }
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                ArrayList<SurveyQuestion> arrayList46 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList46);
                option = arrayList46.get(this$0.i).getOption();
                Intrinsics.checkNotNull(option);
                if (option.size() == 2) {
                    fragmentTeacherSurveyQuestionsBinding31 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding31 != null) {
                        radioButton28 = fragmentTeacherSurveyQuestionsBinding31.option1;
                    } else {
                        radioButton28 = null;
                    }
                    if (radioButton28 != null) {
                        radioButton28.setVisibility(0);
                    }
                    fragmentTeacherSurveyQuestionsBinding32 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding32 != null) {
                        radioButton29 = fragmentTeacherSurveyQuestionsBinding32.option2;
                    } else {
                        radioButton29 = null;
                    }
                    if (radioButton29 != null) {
                        radioButton29.setVisibility(0);
                    }
                    fragmentTeacherSurveyQuestionsBinding33 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding33 != null) {
                        radioButton30 = fragmentTeacherSurveyQuestionsBinding33.option3;
                    } else {
                        radioButton30 = null;
                    }
                    if (radioButton30 != null) {
                        radioButton30.setVisibility(8);
                    }
                    fragmentTeacherSurveyQuestionsBinding34 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding34 != null) {
                        radioButton31 = fragmentTeacherSurveyQuestionsBinding34.option4;
                    } else {
                        radioButton31 = null;
                    }
                    if (radioButton31 != null) {
                        radioButton31.setVisibility(8);
                    }
                    fragmentTeacherSurveyQuestionsBinding35 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding35 != null) {
                        radioButton32 = fragmentTeacherSurveyQuestionsBinding35.option5;
                    } else {
                        radioButton32 = null;
                    }
                    if (radioButton32 != null) {
                        radioButton32.setVisibility(8);
                    }
                    fragmentTeacherSurveyQuestionsBinding36 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding36 != null) {
                        radioButton33 = fragmentTeacherSurveyQuestionsBinding36.option1;
                    } else {
                        radioButton33 = null;
                    }
                    if (radioButton33 != null) {
                        ArrayList<SurveyQuestion> arrayList47 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList47);
                        ArrayList<String> option27 = arrayList47.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option27);
                        String str24 = option27.get(0);
                        Intrinsics.checkNotNullExpressionValue(str24, "surveyResponse!![i].option!![0]");
                        radioButton33.setText(this$0.convertHtmlToString(str24));
                    }
                    fragmentTeacherSurveyQuestionsBinding37 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding37 != null) {
                        radioButton34 = fragmentTeacherSurveyQuestionsBinding37.option2;
                    } else {
                        radioButton34 = null;
                    }
                    if (radioButton34 != null) {
                        ArrayList<SurveyQuestion> arrayList48 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList48);
                        ArrayList<String> option28 = arrayList48.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option28);
                        String str25 = option28.get(1);
                        Intrinsics.checkNotNullExpressionValue(str25, "surveyResponse!![i].option!![1]");
                        radioButton34.setText(this$0.convertHtmlToString(str25));
                    }
                } else {
                    ArrayList<SurveyQuestion> arrayList49 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList49);
                    option2 = arrayList49.get(this$0.i).getOption();
                    Intrinsics.checkNotNull(option2);
                    if (option2.size() == 3) {
                        fragmentTeacherSurveyQuestionsBinding23 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding23 != null) {
                            radioButton20 = fragmentTeacherSurveyQuestionsBinding23.option1;
                        } else {
                            radioButton20 = null;
                        }
                        if (radioButton20 != null) {
                            radioButton20.setVisibility(0);
                        }
                        fragmentTeacherSurveyQuestionsBinding24 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding24 != null) {
                            radioButton21 = fragmentTeacherSurveyQuestionsBinding24.option2;
                        } else {
                            radioButton21 = null;
                        }
                        if (radioButton21 != null) {
                            radioButton21.setVisibility(0);
                        }
                        fragmentTeacherSurveyQuestionsBinding25 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding25 != null) {
                            radioButton22 = fragmentTeacherSurveyQuestionsBinding25.option3;
                        } else {
                            radioButton22 = null;
                        }
                        if (radioButton22 != null) {
                            radioButton22.setVisibility(0);
                        }
                        fragmentTeacherSurveyQuestionsBinding26 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding26 != null) {
                            radioButton23 = fragmentTeacherSurveyQuestionsBinding26.option4;
                        } else {
                            radioButton23 = null;
                        }
                        if (radioButton23 != null) {
                            radioButton23.setVisibility(8);
                        }
                        fragmentTeacherSurveyQuestionsBinding27 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding27 != null) {
                            radioButton24 = fragmentTeacherSurveyQuestionsBinding27.option5;
                        } else {
                            radioButton24 = null;
                        }
                        if (radioButton24 != null) {
                            radioButton24.setVisibility(8);
                        }
                        fragmentTeacherSurveyQuestionsBinding28 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding28 != null) {
                            radioButton25 = fragmentTeacherSurveyQuestionsBinding28.option1;
                        } else {
                            radioButton25 = null;
                        }
                        if (radioButton25 != null) {
                            ArrayList<SurveyQuestion> arrayList50 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList50);
                            ArrayList<String> option29 = arrayList50.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option29);
                            String str26 = option29.get(0);
                            Intrinsics.checkNotNullExpressionValue(str26, "surveyResponse!![i].option!![0]");
                            radioButton25.setText(this$0.convertHtmlToString(str26));
                        }
                        fragmentTeacherSurveyQuestionsBinding29 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding29 != null) {
                            radioButton26 = fragmentTeacherSurveyQuestionsBinding29.option2;
                        } else {
                            radioButton26 = null;
                        }
                        if (radioButton26 != null) {
                            ArrayList<SurveyQuestion> arrayList51 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList51);
                            ArrayList<String> option30 = arrayList51.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option30);
                            String str27 = option30.get(1);
                            Intrinsics.checkNotNullExpressionValue(str27, "surveyResponse!![i].option!![1]");
                            radioButton26.setText(this$0.convertHtmlToString(str27));
                        }
                        fragmentTeacherSurveyQuestionsBinding30 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding30 != null) {
                            radioButton27 = fragmentTeacherSurveyQuestionsBinding30.option3;
                        } else {
                            radioButton27 = null;
                        }
                        if (radioButton27 != null) {
                            ArrayList<SurveyQuestion> arrayList52 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList52);
                            ArrayList<String> option31 = arrayList52.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option31);
                            String str28 = option31.get(2);
                            Intrinsics.checkNotNullExpressionValue(str28, "surveyResponse!![i].option!![2]");
                            radioButton27.setText(this$0.convertHtmlToString(str28));
                        }
                    } else {
                        ArrayList<SurveyQuestion> arrayList53 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList53);
                        option3 = arrayList53.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option3);
                        if (option3.size() == 4) {
                            fragmentTeacherSurveyQuestionsBinding14 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding14 != null) {
                                radioButton11 = fragmentTeacherSurveyQuestionsBinding14.option1;
                            } else {
                                radioButton11 = null;
                            }
                            if (radioButton11 != null) {
                                radioButton11.setVisibility(0);
                            }
                            fragmentTeacherSurveyQuestionsBinding15 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding15 != null) {
                                radioButton12 = fragmentTeacherSurveyQuestionsBinding15.option2;
                            } else {
                                radioButton12 = null;
                            }
                            if (radioButton12 != null) {
                                radioButton12.setVisibility(0);
                            }
                            fragmentTeacherSurveyQuestionsBinding16 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding16 != null) {
                                radioButton13 = fragmentTeacherSurveyQuestionsBinding16.option3;
                            } else {
                                radioButton13 = null;
                            }
                            if (radioButton13 != null) {
                                radioButton13.setVisibility(0);
                            }
                            fragmentTeacherSurveyQuestionsBinding17 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding17 != null) {
                                radioButton14 = fragmentTeacherSurveyQuestionsBinding17.option4;
                            } else {
                                radioButton14 = null;
                            }
                            if (radioButton14 != null) {
                                radioButton14.setVisibility(0);
                            }
                            fragmentTeacherSurveyQuestionsBinding18 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding18 != null) {
                                radioButton15 = fragmentTeacherSurveyQuestionsBinding18.option5;
                            } else {
                                radioButton15 = null;
                            }
                            if (radioButton15 != null) {
                                radioButton15.setVisibility(8);
                            }
                            fragmentTeacherSurveyQuestionsBinding19 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding19 != null) {
                                radioButton16 = fragmentTeacherSurveyQuestionsBinding19.option1;
                            } else {
                                radioButton16 = null;
                            }
                            if (radioButton16 != null) {
                                ArrayList<SurveyQuestion> arrayList54 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList54);
                                ArrayList<String> option32 = arrayList54.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option32);
                                String str29 = option32.get(0);
                                Intrinsics.checkNotNullExpressionValue(str29, "surveyResponse!![i].option!![0]");
                                radioButton16.setText(this$0.convertHtmlToString(str29));
                            }
                            fragmentTeacherSurveyQuestionsBinding20 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding20 != null) {
                                radioButton17 = fragmentTeacherSurveyQuestionsBinding20.option2;
                            } else {
                                radioButton17 = null;
                            }
                            if (radioButton17 != null) {
                                ArrayList<SurveyQuestion> arrayList55 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList55);
                                ArrayList<String> option33 = arrayList55.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option33);
                                String str30 = option33.get(1);
                                Intrinsics.checkNotNullExpressionValue(str30, "surveyResponse!![i].option!![1]");
                                radioButton17.setText(this$0.convertHtmlToString(str30));
                            }
                            fragmentTeacherSurveyQuestionsBinding21 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding21 != null) {
                                radioButton18 = fragmentTeacherSurveyQuestionsBinding21.option3;
                            } else {
                                radioButton18 = null;
                            }
                            if (radioButton18 != null) {
                                ArrayList<SurveyQuestion> arrayList56 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList56);
                                ArrayList<String> option34 = arrayList56.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option34);
                                String str31 = option34.get(2);
                                Intrinsics.checkNotNullExpressionValue(str31, "surveyResponse!![i].option!![2]");
                                radioButton18.setText(this$0.convertHtmlToString(str31));
                            }
                            fragmentTeacherSurveyQuestionsBinding22 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding22 != null) {
                                radioButton19 = fragmentTeacherSurveyQuestionsBinding22.option4;
                            } else {
                                radioButton19 = null;
                            }
                            if (radioButton19 != null) {
                                ArrayList<SurveyQuestion> arrayList57 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList57);
                                ArrayList<String> option35 = arrayList57.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option35);
                                String str32 = option35.get(3);
                                Intrinsics.checkNotNullExpressionValue(str32, "surveyResponse!![i].option!![3]");
                                radioButton19.setText(this$0.convertHtmlToString(str32));
                            }
                        } else {
                            ArrayList<SurveyQuestion> arrayList58 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList58);
                            option4 = arrayList58.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option4);
                            if (option4.size() == 5) {
                                fragmentTeacherSurveyQuestionsBinding4 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding4 != null) {
                                    radioButton = fragmentTeacherSurveyQuestionsBinding4.option1;
                                } else {
                                    radioButton = null;
                                }
                                if (radioButton != null) {
                                    radioButton.setVisibility(0);
                                }
                                fragmentTeacherSurveyQuestionsBinding5 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding5 != null) {
                                    radioButton2 = fragmentTeacherSurveyQuestionsBinding5.option2;
                                } else {
                                    radioButton2 = null;
                                }
                                if (radioButton2 != null) {
                                    radioButton2.setVisibility(0);
                                }
                                fragmentTeacherSurveyQuestionsBinding6 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding6 != null) {
                                    radioButton3 = fragmentTeacherSurveyQuestionsBinding6.option3;
                                } else {
                                    radioButton3 = null;
                                }
                                if (radioButton3 != null) {
                                    radioButton3.setVisibility(0);
                                }
                                fragmentTeacherSurveyQuestionsBinding7 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding7 != null) {
                                    radioButton4 = fragmentTeacherSurveyQuestionsBinding7.option4;
                                } else {
                                    radioButton4 = null;
                                }
                                if (radioButton4 != null) {
                                    radioButton4.setVisibility(0);
                                }
                                fragmentTeacherSurveyQuestionsBinding8 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding8 != null) {
                                    radioButton5 = fragmentTeacherSurveyQuestionsBinding8.option5;
                                } else {
                                    radioButton5 = null;
                                }
                                if (radioButton5 != null) {
                                    radioButton5.setVisibility(0);
                                }
                                fragmentTeacherSurveyQuestionsBinding9 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding9 != null) {
                                    radioButton6 = fragmentTeacherSurveyQuestionsBinding9.option1;
                                } else {
                                    radioButton6 = null;
                                }
                                if (radioButton6 != null) {
                                    ArrayList<SurveyQuestion> arrayList59 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList59);
                                    ArrayList<String> option36 = arrayList59.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option36);
                                    String str33 = option36.get(0);
                                    Intrinsics.checkNotNullExpressionValue(str33, "surveyResponse!![i].option!![0]");
                                    radioButton6.setText(this$0.convertHtmlToString(str33));
                                }
                                fragmentTeacherSurveyQuestionsBinding10 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding10 != null) {
                                    radioButton7 = fragmentTeacherSurveyQuestionsBinding10.option2;
                                } else {
                                    radioButton7 = null;
                                }
                                if (radioButton7 != null) {
                                    ArrayList<SurveyQuestion> arrayList60 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList60);
                                    ArrayList<String> option37 = arrayList60.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option37);
                                    String str34 = option37.get(1);
                                    Intrinsics.checkNotNullExpressionValue(str34, "surveyResponse!![i].option!![1]");
                                    radioButton7.setText(this$0.convertHtmlToString(str34));
                                }
                                fragmentTeacherSurveyQuestionsBinding11 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding11 != null) {
                                    radioButton8 = fragmentTeacherSurveyQuestionsBinding11.option3;
                                } else {
                                    radioButton8 = null;
                                }
                                if (radioButton8 != null) {
                                    ArrayList<SurveyQuestion> arrayList61 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList61);
                                    ArrayList<String> option38 = arrayList61.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option38);
                                    String str35 = option38.get(2);
                                    Intrinsics.checkNotNullExpressionValue(str35, "surveyResponse!![i].option!![2]");
                                    radioButton8.setText(this$0.convertHtmlToString(str35));
                                }
                                fragmentTeacherSurveyQuestionsBinding12 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding12 != null) {
                                    radioButton9 = fragmentTeacherSurveyQuestionsBinding12.option4;
                                } else {
                                    radioButton9 = null;
                                }
                                if (radioButton9 != null) {
                                    ArrayList<SurveyQuestion> arrayList62 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList62);
                                    ArrayList<String> option39 = arrayList62.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option39);
                                    String str36 = option39.get(3);
                                    Intrinsics.checkNotNullExpressionValue(str36, "surveyResponse!![i].option!![3]");
                                    radioButton9.setText(this$0.convertHtmlToString(str36));
                                }
                                fragmentTeacherSurveyQuestionsBinding13 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding13 != null) {
                                    radioButton10 = fragmentTeacherSurveyQuestionsBinding13.option5;
                                } else {
                                    radioButton10 = null;
                                }
                                if (radioButton10 != null) {
                                    ArrayList<SurveyQuestion> arrayList63 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList63);
                                    ArrayList<String> option40 = arrayList63.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option40);
                                    String str37 = option40.get(4);
                                    Intrinsics.checkNotNullExpressionValue(str37, "surveyResponse!![i].option!![4]");
                                    radioButton10.setText(this$0.convertHtmlToString(str37));
                                }
                            }
                        }
                    }
                }
            }
            i = 1;
            fragmentTeacherSurveyQuestionsBinding = this$0.get_binding();
            if (fragmentTeacherSurveyQuestionsBinding != null) {
                textView = fragmentTeacherSurveyQuestionsBinding.teacherSurveyQuestionNo;
            } else {
                textView = null;
            }
            if (textView != null) {
                textView.setText("Question " + (this$0.i + i) + " (Multiple Choice)");
            }
            fragmentTeacherSurveyQuestionsBinding2 = this$0.get_binding();
            if (fragmentTeacherSurveyQuestionsBinding2 != null) {
                linearLayout = fragmentTeacherSurveyQuestionsBinding2.descriptiveAnswerLyt;
            } else {
                linearLayout = null;
            }
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            fragmentTeacherSurveyQuestionsBinding3 = this$0.get_binding();
            if (fragmentTeacherSurveyQuestionsBinding3 != null) {
                linearLayout2 = fragmentTeacherSurveyQuestionsBinding3.multipleAnswerLyt;
            } else {
                linearLayout2 = null;
            }
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            ArrayList<SurveyQuestion> arrayList410 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList410);
            option = arrayList410.get(this$0.i).getOption();
            Intrinsics.checkNotNull(option);
            if (option.size() == 2) {
                fragmentTeacherSurveyQuestionsBinding31 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding31 != null) {
                    radioButton28 = fragmentTeacherSurveyQuestionsBinding31.option1;
                } else {
                    radioButton28 = null;
                }
                if (radioButton28 != null) {
                    radioButton28.setVisibility(0);
                }
                fragmentTeacherSurveyQuestionsBinding32 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding32 != null) {
                    radioButton29 = fragmentTeacherSurveyQuestionsBinding32.option2;
                } else {
                    radioButton29 = null;
                }
                if (radioButton29 != null) {
                    radioButton29.setVisibility(0);
                }
                fragmentTeacherSurveyQuestionsBinding33 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding33 != null) {
                    radioButton30 = fragmentTeacherSurveyQuestionsBinding33.option3;
                } else {
                    radioButton30 = null;
                }
                if (radioButton30 != null) {
                    radioButton30.setVisibility(8);
                }
                fragmentTeacherSurveyQuestionsBinding34 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding34 != null) {
                    radioButton31 = fragmentTeacherSurveyQuestionsBinding34.option4;
                } else {
                    radioButton31 = null;
                }
                if (radioButton31 != null) {
                    radioButton31.setVisibility(8);
                }
                fragmentTeacherSurveyQuestionsBinding35 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding35 != null) {
                    radioButton32 = fragmentTeacherSurveyQuestionsBinding35.option5;
                } else {
                    radioButton32 = null;
                }
                if (radioButton32 != null) {
                    radioButton32.setVisibility(8);
                }
                fragmentTeacherSurveyQuestionsBinding36 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding36 != null) {
                    radioButton33 = fragmentTeacherSurveyQuestionsBinding36.option1;
                } else {
                    radioButton33 = null;
                }
                if (radioButton33 != null) {
                    ArrayList<SurveyQuestion> arrayList411 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList411);
                    ArrayList<String> option210 = arrayList411.get(this$0.i).getOption();
                    Intrinsics.checkNotNull(option210);
                    String str210 = option210.get(0);
                    Intrinsics.checkNotNullExpressionValue(str210, "surveyResponse!![i].option!![0]");
                    radioButton33.setText(this$0.convertHtmlToString(str210));
                }
                fragmentTeacherSurveyQuestionsBinding37 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding37 != null) {
                    radioButton34 = fragmentTeacherSurveyQuestionsBinding37.option2;
                } else {
                    radioButton34 = null;
                }
                if (radioButton34 != null) {
                    ArrayList<SurveyQuestion> arrayList412 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList412);
                    ArrayList<String> option211 = arrayList412.get(this$0.i).getOption();
                    Intrinsics.checkNotNull(option211);
                    String str211 = option211.get(1);
                    Intrinsics.checkNotNullExpressionValue(str211, "surveyResponse!![i].option!![1]");
                    radioButton34.setText(this$0.convertHtmlToString(str211));
                }
            } else {
                ArrayList<SurveyQuestion> arrayList413 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList413);
                option2 = arrayList413.get(this$0.i).getOption();
                Intrinsics.checkNotNull(option2);
                if (option2.size() == 3) {
                    fragmentTeacherSurveyQuestionsBinding23 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding23 != null) {
                        radioButton20 = fragmentTeacherSurveyQuestionsBinding23.option1;
                    } else {
                        radioButton20 = null;
                    }
                    if (radioButton20 != null) {
                        radioButton20.setVisibility(0);
                    }
                    fragmentTeacherSurveyQuestionsBinding24 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding24 != null) {
                        radioButton21 = fragmentTeacherSurveyQuestionsBinding24.option2;
                    } else {
                        radioButton21 = null;
                    }
                    if (radioButton21 != null) {
                        radioButton21.setVisibility(0);
                    }
                    fragmentTeacherSurveyQuestionsBinding25 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding25 != null) {
                        radioButton22 = fragmentTeacherSurveyQuestionsBinding25.option3;
                    } else {
                        radioButton22 = null;
                    }
                    if (radioButton22 != null) {
                        radioButton22.setVisibility(0);
                    }
                    fragmentTeacherSurveyQuestionsBinding26 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding26 != null) {
                        radioButton23 = fragmentTeacherSurveyQuestionsBinding26.option4;
                    } else {
                        radioButton23 = null;
                    }
                    if (radioButton23 != null) {
                        radioButton23.setVisibility(8);
                    }
                    fragmentTeacherSurveyQuestionsBinding27 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding27 != null) {
                        radioButton24 = fragmentTeacherSurveyQuestionsBinding27.option5;
                    } else {
                        radioButton24 = null;
                    }
                    if (radioButton24 != null) {
                        radioButton24.setVisibility(8);
                    }
                    fragmentTeacherSurveyQuestionsBinding28 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding28 != null) {
                        radioButton25 = fragmentTeacherSurveyQuestionsBinding28.option1;
                    } else {
                        radioButton25 = null;
                    }
                    if (radioButton25 != null) {
                        ArrayList<SurveyQuestion> arrayList510 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList510);
                        ArrayList<String> option212 = arrayList510.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option212);
                        String str212 = option212.get(0);
                        Intrinsics.checkNotNullExpressionValue(str212, "surveyResponse!![i].option!![0]");
                        radioButton25.setText(this$0.convertHtmlToString(str212));
                    }
                    fragmentTeacherSurveyQuestionsBinding29 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding29 != null) {
                        radioButton26 = fragmentTeacherSurveyQuestionsBinding29.option2;
                    } else {
                        radioButton26 = null;
                    }
                    if (radioButton26 != null) {
                        ArrayList<SurveyQuestion> arrayList511 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList511);
                        ArrayList<String> option310 = arrayList511.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option310);
                        String str213 = option310.get(1);
                        Intrinsics.checkNotNullExpressionValue(str213, "surveyResponse!![i].option!![1]");
                        radioButton26.setText(this$0.convertHtmlToString(str213));
                    }
                    fragmentTeacherSurveyQuestionsBinding30 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding30 != null) {
                        radioButton27 = fragmentTeacherSurveyQuestionsBinding30.option3;
                    } else {
                        radioButton27 = null;
                    }
                    if (radioButton27 != null) {
                        ArrayList<SurveyQuestion> arrayList512 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList512);
                        ArrayList<String> option311 = arrayList512.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option311);
                        String str214 = option311.get(2);
                        Intrinsics.checkNotNullExpressionValue(str214, "surveyResponse!![i].option!![2]");
                        radioButton27.setText(this$0.convertHtmlToString(str214));
                    }
                } else {
                    ArrayList<SurveyQuestion> arrayList513 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList513);
                    option3 = arrayList513.get(this$0.i).getOption();
                    Intrinsics.checkNotNull(option3);
                    if (option3.size() == 4) {
                        fragmentTeacherSurveyQuestionsBinding14 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding14 != null) {
                            radioButton11 = fragmentTeacherSurveyQuestionsBinding14.option1;
                        } else {
                            radioButton11 = null;
                        }
                        if (radioButton11 != null) {
                            radioButton11.setVisibility(0);
                        }
                        fragmentTeacherSurveyQuestionsBinding15 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding15 != null) {
                            radioButton12 = fragmentTeacherSurveyQuestionsBinding15.option2;
                        } else {
                            radioButton12 = null;
                        }
                        if (radioButton12 != null) {
                            radioButton12.setVisibility(0);
                        }
                        fragmentTeacherSurveyQuestionsBinding16 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding16 != null) {
                            radioButton13 = fragmentTeacherSurveyQuestionsBinding16.option3;
                        } else {
                            radioButton13 = null;
                        }
                        if (radioButton13 != null) {
                            radioButton13.setVisibility(0);
                        }
                        fragmentTeacherSurveyQuestionsBinding17 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding17 != null) {
                            radioButton14 = fragmentTeacherSurveyQuestionsBinding17.option4;
                        } else {
                            radioButton14 = null;
                        }
                        if (radioButton14 != null) {
                            radioButton14.setVisibility(0);
                        }
                        fragmentTeacherSurveyQuestionsBinding18 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding18 != null) {
                            radioButton15 = fragmentTeacherSurveyQuestionsBinding18.option5;
                        } else {
                            radioButton15 = null;
                        }
                        if (radioButton15 != null) {
                            radioButton15.setVisibility(8);
                        }
                        fragmentTeacherSurveyQuestionsBinding19 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding19 != null) {
                            radioButton16 = fragmentTeacherSurveyQuestionsBinding19.option1;
                        } else {
                            radioButton16 = null;
                        }
                        if (radioButton16 != null) {
                            ArrayList<SurveyQuestion> arrayList514 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList514);
                            ArrayList<String> option312 = arrayList514.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option312);
                            String str215 = option312.get(0);
                            Intrinsics.checkNotNullExpressionValue(str215, "surveyResponse!![i].option!![0]");
                            radioButton16.setText(this$0.convertHtmlToString(str215));
                        }
                        fragmentTeacherSurveyQuestionsBinding20 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding20 != null) {
                            radioButton17 = fragmentTeacherSurveyQuestionsBinding20.option2;
                        } else {
                            radioButton17 = null;
                        }
                        if (radioButton17 != null) {
                            ArrayList<SurveyQuestion> arrayList515 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList515);
                            ArrayList<String> option313 = arrayList515.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option313);
                            String str38 = option313.get(1);
                            Intrinsics.checkNotNullExpressionValue(str38, "surveyResponse!![i].option!![1]");
                            radioButton17.setText(this$0.convertHtmlToString(str38));
                        }
                        fragmentTeacherSurveyQuestionsBinding21 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding21 != null) {
                            radioButton18 = fragmentTeacherSurveyQuestionsBinding21.option3;
                        } else {
                            radioButton18 = null;
                        }
                        if (radioButton18 != null) {
                            ArrayList<SurveyQuestion> arrayList516 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList516);
                            ArrayList<String> option314 = arrayList516.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option314);
                            String str39 = option314.get(2);
                            Intrinsics.checkNotNullExpressionValue(str39, "surveyResponse!![i].option!![2]");
                            radioButton18.setText(this$0.convertHtmlToString(str39));
                        }
                        fragmentTeacherSurveyQuestionsBinding22 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding22 != null) {
                            radioButton19 = fragmentTeacherSurveyQuestionsBinding22.option4;
                        } else {
                            radioButton19 = null;
                        }
                        if (radioButton19 != null) {
                            ArrayList<SurveyQuestion> arrayList517 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList517);
                            ArrayList<String> option315 = arrayList517.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option315);
                            String str310 = option315.get(3);
                            Intrinsics.checkNotNullExpressionValue(str310, "surveyResponse!![i].option!![3]");
                            radioButton19.setText(this$0.convertHtmlToString(str310));
                        }
                    } else {
                        ArrayList<SurveyQuestion> arrayList518 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList518);
                        option4 = arrayList518.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option4);
                        if (option4.size() == 5) {
                            fragmentTeacherSurveyQuestionsBinding4 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding4 != null) {
                                radioButton = fragmentTeacherSurveyQuestionsBinding4.option1;
                            } else {
                                radioButton = null;
                            }
                            if (radioButton != null) {
                                radioButton.setVisibility(0);
                            }
                            fragmentTeacherSurveyQuestionsBinding5 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding5 != null) {
                                radioButton2 = fragmentTeacherSurveyQuestionsBinding5.option2;
                            } else {
                                radioButton2 = null;
                            }
                            if (radioButton2 != null) {
                                radioButton2.setVisibility(0);
                            }
                            fragmentTeacherSurveyQuestionsBinding6 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding6 != null) {
                                radioButton3 = fragmentTeacherSurveyQuestionsBinding6.option3;
                            } else {
                                radioButton3 = null;
                            }
                            if (radioButton3 != null) {
                                radioButton3.setVisibility(0);
                            }
                            fragmentTeacherSurveyQuestionsBinding7 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding7 != null) {
                                radioButton4 = fragmentTeacherSurveyQuestionsBinding7.option4;
                            } else {
                                radioButton4 = null;
                            }
                            if (radioButton4 != null) {
                                radioButton4.setVisibility(0);
                            }
                            fragmentTeacherSurveyQuestionsBinding8 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding8 != null) {
                                radioButton5 = fragmentTeacherSurveyQuestionsBinding8.option5;
                            } else {
                                radioButton5 = null;
                            }
                            if (radioButton5 != null) {
                                radioButton5.setVisibility(0);
                            }
                            fragmentTeacherSurveyQuestionsBinding9 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding9 != null) {
                                radioButton6 = fragmentTeacherSurveyQuestionsBinding9.option1;
                            } else {
                                radioButton6 = null;
                            }
                            if (radioButton6 != null) {
                                ArrayList<SurveyQuestion> arrayList519 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList519);
                                ArrayList<String> option316 = arrayList519.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option316);
                                String str311 = option316.get(0);
                                Intrinsics.checkNotNullExpressionValue(str311, "surveyResponse!![i].option!![0]");
                                radioButton6.setText(this$0.convertHtmlToString(str311));
                            }
                            fragmentTeacherSurveyQuestionsBinding10 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding10 != null) {
                                radioButton7 = fragmentTeacherSurveyQuestionsBinding10.option2;
                            } else {
                                radioButton7 = null;
                            }
                            if (radioButton7 != null) {
                                ArrayList<SurveyQuestion> arrayList64 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList64);
                                ArrayList<String> option317 = arrayList64.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option317);
                                String str312 = option317.get(1);
                                Intrinsics.checkNotNullExpressionValue(str312, "surveyResponse!![i].option!![1]");
                                radioButton7.setText(this$0.convertHtmlToString(str312));
                            }
                            fragmentTeacherSurveyQuestionsBinding11 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding11 != null) {
                                radioButton8 = fragmentTeacherSurveyQuestionsBinding11.option3;
                            } else {
                                radioButton8 = null;
                            }
                            if (radioButton8 != null) {
                                ArrayList<SurveyQuestion> arrayList65 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList65);
                                ArrayList<String> option318 = arrayList65.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option318);
                                String str313 = option318.get(2);
                                Intrinsics.checkNotNullExpressionValue(str313, "surveyResponse!![i].option!![2]");
                                radioButton8.setText(this$0.convertHtmlToString(str313));
                            }
                            fragmentTeacherSurveyQuestionsBinding12 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding12 != null) {
                                radioButton9 = fragmentTeacherSurveyQuestionsBinding12.option4;
                            } else {
                                radioButton9 = null;
                            }
                            if (radioButton9 != null) {
                                ArrayList<SurveyQuestion> arrayList66 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList66);
                                ArrayList<String> option319 = arrayList66.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option319);
                                String str314 = option319.get(3);
                                Intrinsics.checkNotNullExpressionValue(str314, "surveyResponse!![i].option!![3]");
                                radioButton9.setText(this$0.convertHtmlToString(str314));
                            }
                            fragmentTeacherSurveyQuestionsBinding13 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding13 != null) {
                                radioButton10 = fragmentTeacherSurveyQuestionsBinding13.option5;
                            } else {
                                radioButton10 = null;
                            }
                            if (radioButton10 != null) {
                                ArrayList<SurveyQuestion> arrayList67 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList67);
                                ArrayList<String> option41 = arrayList67.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option41);
                                String str315 = option41.get(4);
                                Intrinsics.checkNotNullExpressionValue(str315, "surveyResponse!![i].option!![4]");
                                radioButton10.setText(this$0.convertHtmlToString(str315));
                            }
                        }
                    }
                }
            }
        } else {
            ArrayList<SurveyQuestion> arrayList68 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList68);
            if (Intrinsics.areEqual(arrayList68.get(this$0.i).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                if (!Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding151 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding151 != null && (textInputEditText5 = fragmentTeacherSurveyQuestionsBinding151.etDescriptive) != null) {
                        textInputEditText5.setText(this$0.surveyAnswers.get(this$0.i));
                        Unit unit24 = Unit.INSTANCE;
                    }
                } else {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding152 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding152 != null && (textInputEditText4 = fragmentTeacherSurveyQuestionsBinding152.etDescriptive) != null) {
                        textInputEditText4.setText("");
                        Unit unit25 = Unit.INSTANCE;
                    }
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding153 = this$0.get_binding();
                TextView textView23 = fragmentTeacherSurveyQuestionsBinding153 != null ? fragmentTeacherSurveyQuestionsBinding153.teacherSurveyQuestionNo : null;
                if (textView23 != null) {
                    textView23.setText("Question " + (this$0.i + 1) + " (Descriptive)");
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding154 = this$0.get_binding();
                LinearLayout linearLayout13 = fragmentTeacherSurveyQuestionsBinding154 != null ? fragmentTeacherSurveyQuestionsBinding154.descriptiveAnswerLyt : null;
                if (linearLayout13 != null) {
                    linearLayout13.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding155 = this$0.get_binding();
                LinearLayout linearLayout14 = fragmentTeacherSurveyQuestionsBinding155 != null ? fragmentTeacherSurveyQuestionsBinding155.multipleAnswerLyt : null;
                if (linearLayout14 != null) {
                    linearLayout14.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding156 = this$0.get_binding();
                TextView textView24 = fragmentTeacherSurveyQuestionsBinding156 != null ? fragmentTeacherSurveyQuestionsBinding156.teacherSurveyQuestion : null;
                if (textView24 != null) {
                    ArrayList<SurveyQuestion> arrayList69 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList69);
                    String question6 = arrayList69.get(this$0.i).getQuestion();
                    Intrinsics.checkNotNull(question6);
                    textView24.setText("Q ) " + this$0.convertHtmlToString(question6));
                }
            }
        }
        System.out.println((Object) "here8");
        System.out.println(this$0.surveyAnswers);
        System.out.println((Object) "here8");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$3(CourseSurveyQuestionFragment this$0, View view) {
        TextInputEditText textInputEditText;
        TextInputEditText textInputEditText2;
        RadioGroup radioGroup;
        TextInputEditText textInputEditText3;
        TextInputEditText textInputEditText4;
        TextInputEditText textInputEditText5;
        TextInputEditText textInputEditText6;
        TextInputEditText textInputEditText7;
        TextInputEditText textInputEditText8;
        TextInputEditText textInputEditText9;
        TextInputEditText textInputEditText10;
        RadioGroup radioGroup2;
        TextInputEditText textInputEditText11;
        TextInputEditText textInputEditText12;
        TextInputEditText textInputEditText13;
        TextInputEditText textInputEditText14;
        TextInputEditText textInputEditText15;
        TextInputEditText textInputEditText16;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CourseSurveyQuestionAdapter adapter = this$0.getAdapter();
        List<String> list = this$0.surveyAnswers;
        int i = this$0.i;
        adapter.addItems(list, i - 1, this$0.mandatoryQuestions, this$0.attendedOrNot, i - 1);
        int i2 = this$0.i - 1;
        this$0.i = i2;
        if (i2 == 0 && StringsKt.contains$default((CharSequence) this$0.getPreference().getBaseUrl(), (CharSequence) "mbits", false, 2, (Object) null)) {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding = this$0.get_binding();
            CardView cardView = fragmentTeacherSurveyQuestionsBinding != null ? fragmentTeacherSurveyQuestionsBinding.mbitsLyt : null;
            if (cardView != null) {
                cardView.setVisibility(0);
            }
        } else {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding2 = this$0.get_binding();
            CardView cardView2 = fragmentTeacherSurveyQuestionsBinding2 != null ? fragmentTeacherSurveyQuestionsBinding2.mbitsLyt : null;
            if (cardView2 != null) {
                cardView2.setVisibility(8);
            }
        }
        if (!Intrinsics.areEqual(this$0.teacherId, "")) {
            int i3 = this$0.i;
            ArrayList<SurveyQuestion> arrayList = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList);
            if (i3 == arrayList.size() - 4) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding3 = this$0.get_binding();
                System.out.println((Object) String.valueOf((fragmentTeacherSurveyQuestionsBinding3 == null || (textInputEditText16 = fragmentTeacherSurveyQuestionsBinding3.etDescriptive) == null) ? null : textInputEditText16.getText()));
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding4 = this$0.get_binding();
                this$0.strength = String.valueOf((fragmentTeacherSurveyQuestionsBinding4 == null || (textInputEditText15 = fragmentTeacherSurveyQuestionsBinding4.etStrength) == null) ? null : textInputEditText15.getText());
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding5 = this$0.get_binding();
                this$0.remarks = String.valueOf((fragmentTeacherSurveyQuestionsBinding5 == null || (textInputEditText14 = fragmentTeacherSurveyQuestionsBinding5.etRemarks) == null) ? null : textInputEditText14.getText());
                System.out.println((Object) "tech");
                System.out.println(this$0.i + 1);
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding6 = this$0.get_binding();
                String strValueOf = String.valueOf((fragmentTeacherSurveyQuestionsBinding6 == null || (textInputEditText13 = fragmentTeacherSurveyQuestionsBinding6.etDescriptive) == null) ? null : textInputEditText13.getText());
                this$0.lastDesc = strValueOf;
                System.out.println((Object) strValueOf);
                System.out.println((Object) "tech");
            }
            ArrayList<SurveyQuestion> arrayList2 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList2);
            if (Intrinsics.areEqual(arrayList2.get(this$0.i + 1).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                List<String> list2 = this$0.surveyAnswers;
                int i4 = this$0.i + 1;
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding7 = this$0.get_binding();
                list2.set(i4, String.valueOf((fragmentTeacherSurveyQuestionsBinding7 == null || (textInputEditText12 = fragmentTeacherSurveyQuestionsBinding7.etDescriptive) == null) ? null : textInputEditText12.getText()));
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding8 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding8 != null && (textInputEditText11 = fragmentTeacherSurveyQuestionsBinding8.etDescriptive) != null) {
                    textInputEditText11.setText(this$0.surveyAnswers.get(this$0.i));
                    Unit unit = Unit.INSTANCE;
                }
            }
            this$0.flag = false;
            System.out.println(this$0.i);
            System.out.println(this$0.surveyAnswers);
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding9 = this$0.get_binding();
            LinearLayout linearLayout = fragmentTeacherSurveyQuestionsBinding9 != null ? fragmentTeacherSurveyQuestionsBinding9.finalQuestionsLyt : null;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            if (this$0.i == 0) {
                this$0.i = 0;
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding10 = this$0.get_binding();
                MaterialButton materialButton = fragmentTeacherSurveyQuestionsBinding10 != null ? fragmentTeacherSurveyQuestionsBinding10.backBtn : null;
                if (materialButton != null) {
                    materialButton.setVisibility(4);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding11 = this$0.get_binding();
                MaterialButton materialButton2 = fragmentTeacherSurveyQuestionsBinding11 != null ? fragmentTeacherSurveyQuestionsBinding11.nextBtn : null;
                if (materialButton2 != null) {
                    materialButton2.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding12 = this$0.get_binding();
                MaterialButton materialButton3 = fragmentTeacherSurveyQuestionsBinding12 != null ? fragmentTeacherSurveyQuestionsBinding12.finishBtn : null;
                if (materialButton3 != null) {
                    materialButton3.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding13 = this$0.get_binding();
                TextView textView = fragmentTeacherSurveyQuestionsBinding13 != null ? fragmentTeacherSurveyQuestionsBinding13.questionTv : null;
                if (textView != null) {
                    textView.setVisibility(0);
                }
            } else {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding14 = this$0.get_binding();
                MaterialButton materialButton4 = fragmentTeacherSurveyQuestionsBinding14 != null ? fragmentTeacherSurveyQuestionsBinding14.backBtn : null;
                if (materialButton4 != null) {
                    materialButton4.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding15 = this$0.get_binding();
                MaterialButton materialButton5 = fragmentTeacherSurveyQuestionsBinding15 != null ? fragmentTeacherSurveyQuestionsBinding15.nextBtn : null;
                if (materialButton5 != null) {
                    materialButton5.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding16 = this$0.get_binding();
                MaterialButton materialButton6 = fragmentTeacherSurveyQuestionsBinding16 != null ? fragmentTeacherSurveyQuestionsBinding16.finishBtn : null;
                if (materialButton6 != null) {
                    materialButton6.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding17 = this$0.get_binding();
                TextView textView2 = fragmentTeacherSurveyQuestionsBinding17 != null ? fragmentTeacherSurveyQuestionsBinding17.questionTv : null;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
            }
            ArrayList<SurveyQuestion> arrayList3 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList3);
            String required = arrayList3.get(this$0.i).getRequired();
            Intrinsics.checkNotNull(required);
            if (Intrinsics.areEqual(required, "true")) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding18 = this$0.get_binding();
                TextView textView3 = fragmentTeacherSurveyQuestionsBinding18 != null ? fragmentTeacherSurveyQuestionsBinding18.requiredTv : null;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
            } else {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding19 = this$0.get_binding();
                TextView textView4 = fragmentTeacherSurveyQuestionsBinding19 != null ? fragmentTeacherSurveyQuestionsBinding19.requiredTv : null;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
            }
            int i5 = this$0.i;
            ArrayList<SurveyQuestion> arrayList4 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList4);
            if (i5 <= arrayList4.size() - 3) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding20 = this$0.get_binding();
                TextView textView5 = fragmentTeacherSurveyQuestionsBinding20 != null ? fragmentTeacherSurveyQuestionsBinding20.teacherSurveyQuestion : null;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding21 = this$0.get_binding();
                TextView textView6 = fragmentTeacherSurveyQuestionsBinding21 != null ? fragmentTeacherSurveyQuestionsBinding21.teacherSurveyQuestion : null;
                if (textView6 != null) {
                    ArrayList<SurveyQuestion> arrayList5 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList5);
                    String question = arrayList5.get(this$0.i).getQuestion();
                    Intrinsics.checkNotNull(question);
                    textView6.setText(this$0.convertHtmlToString(question));
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding22 = this$0.get_binding();
                TextView textView7 = fragmentTeacherSurveyQuestionsBinding22 != null ? fragmentTeacherSurveyQuestionsBinding22.teacherSurveyQuestion : null;
                if (textView7 != null) {
                    ArrayList<SurveyQuestion> arrayList6 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList6);
                    String question2 = arrayList6.get(this$0.i).getQuestion();
                    Intrinsics.checkNotNull(question2);
                    textView7.setText("Q) " + this$0.convertHtmlToString(question2));
                }
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding23 = this$0.get_binding();
            TextView textView8 = fragmentTeacherSurveyQuestionsBinding23 != null ? fragmentTeacherSurveyQuestionsBinding23.questionTv : null;
            if (textView8 != null) {
                int i6 = this$0.i + 1;
                ArrayList<SurveyQuestion> arrayList7 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList7);
                textView8.setText(i6 + RemoteSettings.FORWARD_SLASH_STRING + (arrayList7.size() - 2));
            }
            ArrayList<SurveyQuestion> arrayList8 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList8);
            if (Intrinsics.areEqual(arrayList8.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding24 = this$0.get_binding();
                TextView textView9 = fragmentTeacherSurveyQuestionsBinding24 != null ? fragmentTeacherSurveyQuestionsBinding24.teacherSurveyQuestionNo : null;
                if (textView9 != null) {
                    textView9.setText("Question " + (this$0.i + 1) + " (Multiple Choice)");
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding25 = this$0.get_binding();
                LinearLayout linearLayout2 = fragmentTeacherSurveyQuestionsBinding25 != null ? fragmentTeacherSurveyQuestionsBinding25.descriptiveAnswerLyt : null;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding26 = this$0.get_binding();
                LinearLayout linearLayout3 = fragmentTeacherSurveyQuestionsBinding26 != null ? fragmentTeacherSurveyQuestionsBinding26.multipleAnswerLyt : null;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(0);
                }
                if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding27 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding27 != null && (radioGroup2 = fragmentTeacherSurveyQuestionsBinding27.teacherSurveyQuestionsMultiple) != null) {
                        radioGroup2.clearCheck();
                        Unit unit2 = Unit.INSTANCE;
                    }
                } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "0")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding28 = this$0.get_binding();
                    RadioButton radioButton = fragmentTeacherSurveyQuestionsBinding28 != null ? fragmentTeacherSurveyQuestionsBinding28.option1 : null;
                    if (radioButton != null) {
                        radioButton.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding29 = this$0.get_binding();
                    RadioButton radioButton2 = fragmentTeacherSurveyQuestionsBinding29 != null ? fragmentTeacherSurveyQuestionsBinding29.option2 : null;
                    if (radioButton2 != null) {
                        radioButton2.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "2")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding30 = this$0.get_binding();
                    RadioButton radioButton3 = fragmentTeacherSurveyQuestionsBinding30 != null ? fragmentTeacherSurveyQuestionsBinding30.option3 : null;
                    if (radioButton3 != null) {
                        radioButton3.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), ExifInterface.GPS_MEASUREMENT_3D)) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding31 = this$0.get_binding();
                    RadioButton radioButton4 = fragmentTeacherSurveyQuestionsBinding31 != null ? fragmentTeacherSurveyQuestionsBinding31.option4 : null;
                    if (radioButton4 != null) {
                        radioButton4.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "4")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding32 = this$0.get_binding();
                    RadioButton radioButton5 = fragmentTeacherSurveyQuestionsBinding32 != null ? fragmentTeacherSurveyQuestionsBinding32.option5 : null;
                    if (radioButton5 != null) {
                        radioButton5.setChecked(true);
                    }
                }
                ArrayList<SurveyQuestion> arrayList9 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList9);
                ArrayList<String> option = arrayList9.get(this$0.i).getOption();
                Intrinsics.checkNotNull(option);
                if (option.size() == 2) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding33 = this$0.get_binding();
                    RadioButton radioButton6 = fragmentTeacherSurveyQuestionsBinding33 != null ? fragmentTeacherSurveyQuestionsBinding33.option1 : null;
                    if (radioButton6 != null) {
                        radioButton6.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding34 = this$0.get_binding();
                    RadioButton radioButton7 = fragmentTeacherSurveyQuestionsBinding34 != null ? fragmentTeacherSurveyQuestionsBinding34.option2 : null;
                    if (radioButton7 != null) {
                        radioButton7.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding35 = this$0.get_binding();
                    RadioButton radioButton8 = fragmentTeacherSurveyQuestionsBinding35 != null ? fragmentTeacherSurveyQuestionsBinding35.option3 : null;
                    if (radioButton8 != null) {
                        radioButton8.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding36 = this$0.get_binding();
                    RadioButton radioButton9 = fragmentTeacherSurveyQuestionsBinding36 != null ? fragmentTeacherSurveyQuestionsBinding36.option4 : null;
                    if (radioButton9 != null) {
                        radioButton9.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding37 = this$0.get_binding();
                    RadioButton radioButton10 = fragmentTeacherSurveyQuestionsBinding37 != null ? fragmentTeacherSurveyQuestionsBinding37.option5 : null;
                    if (radioButton10 != null) {
                        radioButton10.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding38 = this$0.get_binding();
                    RadioButton radioButton11 = fragmentTeacherSurveyQuestionsBinding38 != null ? fragmentTeacherSurveyQuestionsBinding38.option1 : null;
                    if (radioButton11 != null) {
                        ArrayList<SurveyQuestion> arrayList10 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList10);
                        ArrayList<String> option2 = arrayList10.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option2);
                        String str = option2.get(0);
                        Intrinsics.checkNotNullExpressionValue(str, "surveyResponse!![i].option!![0]");
                        radioButton11.setText(this$0.convertHtmlToString(str));
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding39 = this$0.get_binding();
                    RadioButton radioButton12 = fragmentTeacherSurveyQuestionsBinding39 != null ? fragmentTeacherSurveyQuestionsBinding39.option2 : null;
                    if (radioButton12 != null) {
                        ArrayList<SurveyQuestion> arrayList11 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList11);
                        ArrayList<String> option3 = arrayList11.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option3);
                        String str2 = option3.get(1);
                        Intrinsics.checkNotNullExpressionValue(str2, "surveyResponse!![i].option!![1]");
                        radioButton12.setText(this$0.convertHtmlToString(str2));
                    }
                } else {
                    ArrayList<SurveyQuestion> arrayList12 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList12);
                    ArrayList<String> option4 = arrayList12.get(this$0.i).getOption();
                    Intrinsics.checkNotNull(option4);
                    if (option4.size() == 3) {
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding40 = this$0.get_binding();
                        RadioButton radioButton13 = fragmentTeacherSurveyQuestionsBinding40 != null ? fragmentTeacherSurveyQuestionsBinding40.option1 : null;
                        if (radioButton13 != null) {
                            radioButton13.setVisibility(0);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding41 = this$0.get_binding();
                        RadioButton radioButton14 = fragmentTeacherSurveyQuestionsBinding41 != null ? fragmentTeacherSurveyQuestionsBinding41.option2 : null;
                        if (radioButton14 != null) {
                            radioButton14.setVisibility(0);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding42 = this$0.get_binding();
                        RadioButton radioButton15 = fragmentTeacherSurveyQuestionsBinding42 != null ? fragmentTeacherSurveyQuestionsBinding42.option3 : null;
                        if (radioButton15 != null) {
                            radioButton15.setVisibility(0);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding43 = this$0.get_binding();
                        RadioButton radioButton16 = fragmentTeacherSurveyQuestionsBinding43 != null ? fragmentTeacherSurveyQuestionsBinding43.option4 : null;
                        if (radioButton16 != null) {
                            radioButton16.setVisibility(8);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding44 = this$0.get_binding();
                        RadioButton radioButton17 = fragmentTeacherSurveyQuestionsBinding44 != null ? fragmentTeacherSurveyQuestionsBinding44.option5 : null;
                        if (radioButton17 != null) {
                            radioButton17.setVisibility(8);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding45 = this$0.get_binding();
                        RadioButton radioButton18 = fragmentTeacherSurveyQuestionsBinding45 != null ? fragmentTeacherSurveyQuestionsBinding45.option1 : null;
                        if (radioButton18 != null) {
                            ArrayList<SurveyQuestion> arrayList13 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList13);
                            ArrayList<String> option5 = arrayList13.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option5);
                            String str3 = option5.get(0);
                            Intrinsics.checkNotNullExpressionValue(str3, "surveyResponse!![i].option!![0]");
                            radioButton18.setText(this$0.convertHtmlToString(str3));
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding46 = this$0.get_binding();
                        RadioButton radioButton19 = fragmentTeacherSurveyQuestionsBinding46 != null ? fragmentTeacherSurveyQuestionsBinding46.option2 : null;
                        if (radioButton19 != null) {
                            ArrayList<SurveyQuestion> arrayList14 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList14);
                            ArrayList<String> option6 = arrayList14.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option6);
                            String str4 = option6.get(1);
                            Intrinsics.checkNotNullExpressionValue(str4, "surveyResponse!![i].option!![1]");
                            radioButton19.setText(this$0.convertHtmlToString(str4));
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding47 = this$0.get_binding();
                        RadioButton radioButton20 = fragmentTeacherSurveyQuestionsBinding47 != null ? fragmentTeacherSurveyQuestionsBinding47.option3 : null;
                        if (radioButton20 != null) {
                            ArrayList<SurveyQuestion> arrayList15 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList15);
                            ArrayList<String> option7 = arrayList15.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option7);
                            String str5 = option7.get(2);
                            Intrinsics.checkNotNullExpressionValue(str5, "surveyResponse!![i].option!![2]");
                            radioButton20.setText(this$0.convertHtmlToString(str5));
                        }
                    } else {
                        ArrayList<SurveyQuestion> arrayList16 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList16);
                        ArrayList<String> option8 = arrayList16.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option8);
                        if (option8.size() == 4) {
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding48 = this$0.get_binding();
                            RadioButton radioButton21 = fragmentTeacherSurveyQuestionsBinding48 != null ? fragmentTeacherSurveyQuestionsBinding48.option1 : null;
                            if (radioButton21 != null) {
                                radioButton21.setVisibility(0);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding49 = this$0.get_binding();
                            RadioButton radioButton22 = fragmentTeacherSurveyQuestionsBinding49 != null ? fragmentTeacherSurveyQuestionsBinding49.option2 : null;
                            if (radioButton22 != null) {
                                radioButton22.setVisibility(0);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding50 = this$0.get_binding();
                            RadioButton radioButton23 = fragmentTeacherSurveyQuestionsBinding50 != null ? fragmentTeacherSurveyQuestionsBinding50.option3 : null;
                            if (radioButton23 != null) {
                                radioButton23.setVisibility(0);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding51 = this$0.get_binding();
                            RadioButton radioButton24 = fragmentTeacherSurveyQuestionsBinding51 != null ? fragmentTeacherSurveyQuestionsBinding51.option4 : null;
                            if (radioButton24 != null) {
                                radioButton24.setVisibility(0);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding52 = this$0.get_binding();
                            RadioButton radioButton25 = fragmentTeacherSurveyQuestionsBinding52 != null ? fragmentTeacherSurveyQuestionsBinding52.option5 : null;
                            if (radioButton25 != null) {
                                radioButton25.setVisibility(8);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding53 = this$0.get_binding();
                            RadioButton radioButton26 = fragmentTeacherSurveyQuestionsBinding53 != null ? fragmentTeacherSurveyQuestionsBinding53.option1 : null;
                            if (radioButton26 != null) {
                                ArrayList<SurveyQuestion> arrayList17 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList17);
                                ArrayList<String> option9 = arrayList17.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option9);
                                String str6 = option9.get(0);
                                Intrinsics.checkNotNullExpressionValue(str6, "surveyResponse!![i].option!![0]");
                                radioButton26.setText(this$0.convertHtmlToString(str6));
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding54 = this$0.get_binding();
                            RadioButton radioButton27 = fragmentTeacherSurveyQuestionsBinding54 != null ? fragmentTeacherSurveyQuestionsBinding54.option2 : null;
                            if (radioButton27 != null) {
                                ArrayList<SurveyQuestion> arrayList18 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList18);
                                ArrayList<String> option10 = arrayList18.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option10);
                                String str7 = option10.get(1);
                                Intrinsics.checkNotNullExpressionValue(str7, "surveyResponse!![i].option!![1]");
                                radioButton27.setText(this$0.convertHtmlToString(str7));
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding55 = this$0.get_binding();
                            RadioButton radioButton28 = fragmentTeacherSurveyQuestionsBinding55 != null ? fragmentTeacherSurveyQuestionsBinding55.option3 : null;
                            if (radioButton28 != null) {
                                ArrayList<SurveyQuestion> arrayList19 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList19);
                                ArrayList<String> option11 = arrayList19.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option11);
                                String str8 = option11.get(2);
                                Intrinsics.checkNotNullExpressionValue(str8, "surveyResponse!![i].option!![2]");
                                radioButton28.setText(this$0.convertHtmlToString(str8));
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding56 = this$0.get_binding();
                            RadioButton radioButton29 = fragmentTeacherSurveyQuestionsBinding56 != null ? fragmentTeacherSurveyQuestionsBinding56.option4 : null;
                            if (radioButton29 != null) {
                                ArrayList<SurveyQuestion> arrayList20 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList20);
                                ArrayList<String> option12 = arrayList20.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option12);
                                String str9 = option12.get(3);
                                Intrinsics.checkNotNullExpressionValue(str9, "surveyResponse!![i].option!![3]");
                                radioButton29.setText(this$0.convertHtmlToString(str9));
                            }
                        } else {
                            ArrayList<SurveyQuestion> arrayList21 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList21);
                            ArrayList<String> option13 = arrayList21.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option13);
                            if (option13.size() == 5) {
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding57 = this$0.get_binding();
                                RadioButton radioButton30 = fragmentTeacherSurveyQuestionsBinding57 != null ? fragmentTeacherSurveyQuestionsBinding57.option1 : null;
                                if (radioButton30 != null) {
                                    radioButton30.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding58 = this$0.get_binding();
                                RadioButton radioButton31 = fragmentTeacherSurveyQuestionsBinding58 != null ? fragmentTeacherSurveyQuestionsBinding58.option2 : null;
                                if (radioButton31 != null) {
                                    radioButton31.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding59 = this$0.get_binding();
                                RadioButton radioButton32 = fragmentTeacherSurveyQuestionsBinding59 != null ? fragmentTeacherSurveyQuestionsBinding59.option3 : null;
                                if (radioButton32 != null) {
                                    radioButton32.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding60 = this$0.get_binding();
                                RadioButton radioButton33 = fragmentTeacherSurveyQuestionsBinding60 != null ? fragmentTeacherSurveyQuestionsBinding60.option4 : null;
                                if (radioButton33 != null) {
                                    radioButton33.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding61 = this$0.get_binding();
                                RadioButton radioButton34 = fragmentTeacherSurveyQuestionsBinding61 != null ? fragmentTeacherSurveyQuestionsBinding61.option5 : null;
                                if (radioButton34 != null) {
                                    radioButton34.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding62 = this$0.get_binding();
                                RadioButton radioButton35 = fragmentTeacherSurveyQuestionsBinding62 != null ? fragmentTeacherSurveyQuestionsBinding62.option1 : null;
                                if (radioButton35 != null) {
                                    ArrayList<SurveyQuestion> arrayList22 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList22);
                                    ArrayList<String> option14 = arrayList22.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option14);
                                    String str10 = option14.get(0);
                                    Intrinsics.checkNotNullExpressionValue(str10, "surveyResponse!![i].option!![0]");
                                    radioButton35.setText(this$0.convertHtmlToString(str10));
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding63 = this$0.get_binding();
                                RadioButton radioButton36 = fragmentTeacherSurveyQuestionsBinding63 != null ? fragmentTeacherSurveyQuestionsBinding63.option2 : null;
                                if (radioButton36 != null) {
                                    ArrayList<SurveyQuestion> arrayList23 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList23);
                                    ArrayList<String> option15 = arrayList23.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option15);
                                    String str11 = option15.get(1);
                                    Intrinsics.checkNotNullExpressionValue(str11, "surveyResponse!![i].option!![1]");
                                    radioButton36.setText(this$0.convertHtmlToString(str11));
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding64 = this$0.get_binding();
                                RadioButton radioButton37 = fragmentTeacherSurveyQuestionsBinding64 != null ? fragmentTeacherSurveyQuestionsBinding64.option3 : null;
                                if (radioButton37 != null) {
                                    ArrayList<SurveyQuestion> arrayList24 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList24);
                                    ArrayList<String> option16 = arrayList24.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option16);
                                    String str12 = option16.get(2);
                                    Intrinsics.checkNotNullExpressionValue(str12, "surveyResponse!![i].option!![2]");
                                    radioButton37.setText(this$0.convertHtmlToString(str12));
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding65 = this$0.get_binding();
                                RadioButton radioButton38 = fragmentTeacherSurveyQuestionsBinding65 != null ? fragmentTeacherSurveyQuestionsBinding65.option4 : null;
                                if (radioButton38 != null) {
                                    ArrayList<SurveyQuestion> arrayList25 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList25);
                                    ArrayList<String> option17 = arrayList25.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option17);
                                    String str13 = option17.get(3);
                                    Intrinsics.checkNotNullExpressionValue(str13, "surveyResponse!![i].option!![3]");
                                    radioButton38.setText(this$0.convertHtmlToString(str13));
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding66 = this$0.get_binding();
                                RadioButton radioButton39 = fragmentTeacherSurveyQuestionsBinding66 != null ? fragmentTeacherSurveyQuestionsBinding66.option5 : null;
                                if (radioButton39 != null) {
                                    ArrayList<SurveyQuestion> arrayList26 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList26);
                                    ArrayList<String> option18 = arrayList26.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option18);
                                    String str14 = option18.get(4);
                                    Intrinsics.checkNotNullExpressionValue(str14, "surveyResponse!![i].option!![4]");
                                    radioButton39.setText(this$0.convertHtmlToString(str14));
                                }
                            }
                        }
                    }
                }
            } else {
                ArrayList<SurveyQuestion> arrayList27 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList27);
                if (Intrinsics.areEqual(arrayList27.get(this$0.i).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                    if (!Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "")) {
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding67 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding67 != null && (textInputEditText10 = fragmentTeacherSurveyQuestionsBinding67.etDescriptive) != null) {
                            textInputEditText10.setText(this$0.surveyAnswers.get(this$0.i));
                            Unit unit3 = Unit.INSTANCE;
                        }
                    } else {
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding68 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding68 != null && (textInputEditText9 = fragmentTeacherSurveyQuestionsBinding68.etDescriptive) != null) {
                            textInputEditText9.setText("");
                            Unit unit4 = Unit.INSTANCE;
                        }
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding69 = this$0.get_binding();
                    TextView textView10 = fragmentTeacherSurveyQuestionsBinding69 != null ? fragmentTeacherSurveyQuestionsBinding69.teacherSurveyQuestionNo : null;
                    if (textView10 != null) {
                        textView10.setText("Question " + (this$0.i + 1) + " (Descriptive)");
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding70 = this$0.get_binding();
                    LinearLayout linearLayout4 = fragmentTeacherSurveyQuestionsBinding70 != null ? fragmentTeacherSurveyQuestionsBinding70.descriptiveAnswerLyt : null;
                    if (linearLayout4 != null) {
                        linearLayout4.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding71 = this$0.get_binding();
                    LinearLayout linearLayout5 = fragmentTeacherSurveyQuestionsBinding71 != null ? fragmentTeacherSurveyQuestionsBinding71.multipleAnswerLyt : null;
                    if (linearLayout5 != null) {
                        linearLayout5.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding72 = this$0.get_binding();
                    TextView textView11 = fragmentTeacherSurveyQuestionsBinding72 != null ? fragmentTeacherSurveyQuestionsBinding72.teacherSurveyQuestion : null;
                    if (textView11 != null) {
                        ArrayList<SurveyQuestion> arrayList28 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList28);
                        String question3 = arrayList28.get(this$0.i).getQuestion();
                        Intrinsics.checkNotNull(question3);
                        textView11.setText("Q ) " + this$0.convertHtmlToString(question3));
                    }
                }
            }
        } else {
            int i7 = this$0.i;
            ArrayList<SurveyQuestion> arrayList29 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList29);
            if (i7 == arrayList29.size() - 3) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding73 = this$0.get_binding();
                System.out.println((Object) String.valueOf((fragmentTeacherSurveyQuestionsBinding73 == null || (textInputEditText8 = fragmentTeacherSurveyQuestionsBinding73.etDescriptive) == null) ? null : textInputEditText8.getText()));
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding74 = this$0.get_binding();
                this$0.strength = String.valueOf((fragmentTeacherSurveyQuestionsBinding74 == null || (textInputEditText7 = fragmentTeacherSurveyQuestionsBinding74.etStrength) == null) ? null : textInputEditText7.getText());
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding75 = this$0.get_binding();
                this$0.remarks = String.valueOf((fragmentTeacherSurveyQuestionsBinding75 == null || (textInputEditText6 = fragmentTeacherSurveyQuestionsBinding75.etRemarks) == null) ? null : textInputEditText6.getText());
                System.out.println((Object) "tech");
                System.out.println(this$0.i + 1);
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding76 = this$0.get_binding();
                String strValueOf2 = String.valueOf((fragmentTeacherSurveyQuestionsBinding76 == null || (textInputEditText5 = fragmentTeacherSurveyQuestionsBinding76.etDescriptive) == null) ? null : textInputEditText5.getText());
                this$0.lastDesc = strValueOf2;
                System.out.println((Object) strValueOf2);
                System.out.println((Object) "tech");
            }
            ArrayList<SurveyQuestion> arrayList30 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList30);
            if (Intrinsics.areEqual(arrayList30.get(this$0.i + 1).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                List<String> list3 = this$0.surveyAnswers;
                int i8 = this$0.i + 1;
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding77 = this$0.get_binding();
                list3.set(i8, String.valueOf((fragmentTeacherSurveyQuestionsBinding77 == null || (textInputEditText4 = fragmentTeacherSurveyQuestionsBinding77.etDescriptive) == null) ? null : textInputEditText4.getText()));
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding78 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding78 != null && (textInputEditText3 = fragmentTeacherSurveyQuestionsBinding78.etDescriptive) != null) {
                    textInputEditText3.setText(this$0.surveyAnswers.get(this$0.i));
                    Unit unit5 = Unit.INSTANCE;
                }
            }
            this$0.flag = false;
            System.out.println(this$0.i);
            System.out.println(this$0.surveyAnswers);
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding79 = this$0.get_binding();
            LinearLayout linearLayout6 = fragmentTeacherSurveyQuestionsBinding79 != null ? fragmentTeacherSurveyQuestionsBinding79.finalQuestionsLyt : null;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(8);
            }
            if (this$0.i == 0) {
                this$0.i = 0;
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding80 = this$0.get_binding();
                MaterialButton materialButton7 = fragmentTeacherSurveyQuestionsBinding80 != null ? fragmentTeacherSurveyQuestionsBinding80.backBtn : null;
                if (materialButton7 != null) {
                    materialButton7.setVisibility(4);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding81 = this$0.get_binding();
                MaterialButton materialButton8 = fragmentTeacherSurveyQuestionsBinding81 != null ? fragmentTeacherSurveyQuestionsBinding81.nextBtn : null;
                if (materialButton8 != null) {
                    materialButton8.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding82 = this$0.get_binding();
                MaterialButton materialButton9 = fragmentTeacherSurveyQuestionsBinding82 != null ? fragmentTeacherSurveyQuestionsBinding82.finishBtn : null;
                if (materialButton9 != null) {
                    materialButton9.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding83 = this$0.get_binding();
                TextView textView12 = fragmentTeacherSurveyQuestionsBinding83 != null ? fragmentTeacherSurveyQuestionsBinding83.questionTv : null;
                if (textView12 != null) {
                    textView12.setVisibility(0);
                }
            } else {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding84 = this$0.get_binding();
                MaterialButton materialButton10 = fragmentTeacherSurveyQuestionsBinding84 != null ? fragmentTeacherSurveyQuestionsBinding84.backBtn : null;
                if (materialButton10 != null) {
                    materialButton10.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding85 = this$0.get_binding();
                MaterialButton materialButton11 = fragmentTeacherSurveyQuestionsBinding85 != null ? fragmentTeacherSurveyQuestionsBinding85.nextBtn : null;
                if (materialButton11 != null) {
                    materialButton11.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding86 = this$0.get_binding();
                MaterialButton materialButton12 = fragmentTeacherSurveyQuestionsBinding86 != null ? fragmentTeacherSurveyQuestionsBinding86.finishBtn : null;
                if (materialButton12 != null) {
                    materialButton12.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding87 = this$0.get_binding();
                TextView textView13 = fragmentTeacherSurveyQuestionsBinding87 != null ? fragmentTeacherSurveyQuestionsBinding87.questionTv : null;
                if (textView13 != null) {
                    textView13.setVisibility(0);
                }
            }
            ArrayList<SurveyQuestion> arrayList31 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList31);
            String required2 = arrayList31.get(this$0.i).getRequired();
            Intrinsics.checkNotNull(required2);
            if (Intrinsics.areEqual(required2, "true")) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding88 = this$0.get_binding();
                TextView textView14 = fragmentTeacherSurveyQuestionsBinding88 != null ? fragmentTeacherSurveyQuestionsBinding88.requiredTv : null;
                if (textView14 != null) {
                    textView14.setVisibility(0);
                }
            } else {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding89 = this$0.get_binding();
                TextView textView15 = fragmentTeacherSurveyQuestionsBinding89 != null ? fragmentTeacherSurveyQuestionsBinding89.requiredTv : null;
                if (textView15 != null) {
                    textView15.setVisibility(8);
                }
            }
            int i9 = this$0.i;
            ArrayList<SurveyQuestion> arrayList32 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList32);
            if (i9 <= arrayList32.size() - 2) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding90 = this$0.get_binding();
                TextView textView16 = fragmentTeacherSurveyQuestionsBinding90 != null ? fragmentTeacherSurveyQuestionsBinding90.teacherSurveyQuestion : null;
                if (textView16 != null) {
                    textView16.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding91 = this$0.get_binding();
                TextView textView17 = fragmentTeacherSurveyQuestionsBinding91 != null ? fragmentTeacherSurveyQuestionsBinding91.teacherSurveyQuestion : null;
                if (textView17 != null) {
                    ArrayList<SurveyQuestion> arrayList33 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList33);
                    String question4 = arrayList33.get(this$0.i).getQuestion();
                    Intrinsics.checkNotNull(question4);
                    textView17.setText(this$0.convertHtmlToString(question4));
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding92 = this$0.get_binding();
                TextView textView18 = fragmentTeacherSurveyQuestionsBinding92 != null ? fragmentTeacherSurveyQuestionsBinding92.teacherSurveyQuestion : null;
                if (textView18 != null) {
                    ArrayList<SurveyQuestion> arrayList34 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList34);
                    String question5 = arrayList34.get(this$0.i).getQuestion();
                    Intrinsics.checkNotNull(question5);
                    textView18.setText("Q) " + this$0.convertHtmlToString(question5));
                }
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding93 = this$0.get_binding();
            TextView textView19 = fragmentTeacherSurveyQuestionsBinding93 != null ? fragmentTeacherSurveyQuestionsBinding93.questionTv : null;
            if (textView19 != null) {
                int i10 = this$0.i + 1;
                ArrayList<SurveyQuestion> arrayList35 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList35);
                textView19.setText(i10 + RemoteSettings.FORWARD_SLASH_STRING + (arrayList35.size() - 1));
            }
            ArrayList<SurveyQuestion> arrayList36 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList36);
            if (Intrinsics.areEqual(arrayList36.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding94 = this$0.get_binding();
                TextView textView20 = fragmentTeacherSurveyQuestionsBinding94 != null ? fragmentTeacherSurveyQuestionsBinding94.teacherSurveyQuestionNo : null;
                if (textView20 != null) {
                    textView20.setText("Question " + (this$0.i + 1) + " (Multiple Choice)");
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding95 = this$0.get_binding();
                LinearLayout linearLayout7 = fragmentTeacherSurveyQuestionsBinding95 != null ? fragmentTeacherSurveyQuestionsBinding95.descriptiveAnswerLyt : null;
                if (linearLayout7 != null) {
                    linearLayout7.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding96 = this$0.get_binding();
                LinearLayout linearLayout8 = fragmentTeacherSurveyQuestionsBinding96 != null ? fragmentTeacherSurveyQuestionsBinding96.multipleAnswerLyt : null;
                if (linearLayout8 != null) {
                    linearLayout8.setVisibility(0);
                }
                if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding97 = this$0.get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding97 != null && (radioGroup = fragmentTeacherSurveyQuestionsBinding97.teacherSurveyQuestionsMultiple) != null) {
                        radioGroup.clearCheck();
                        Unit unit6 = Unit.INSTANCE;
                    }
                } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "0")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding98 = this$0.get_binding();
                    RadioButton radioButton40 = fragmentTeacherSurveyQuestionsBinding98 != null ? fragmentTeacherSurveyQuestionsBinding98.option1 : null;
                    if (radioButton40 != null) {
                        radioButton40.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding99 = this$0.get_binding();
                    RadioButton radioButton41 = fragmentTeacherSurveyQuestionsBinding99 != null ? fragmentTeacherSurveyQuestionsBinding99.option2 : null;
                    if (radioButton41 != null) {
                        radioButton41.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "2")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding100 = this$0.get_binding();
                    RadioButton radioButton42 = fragmentTeacherSurveyQuestionsBinding100 != null ? fragmentTeacherSurveyQuestionsBinding100.option3 : null;
                    if (radioButton42 != null) {
                        radioButton42.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), ExifInterface.GPS_MEASUREMENT_3D)) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding101 = this$0.get_binding();
                    RadioButton radioButton43 = fragmentTeacherSurveyQuestionsBinding101 != null ? fragmentTeacherSurveyQuestionsBinding101.option4 : null;
                    if (radioButton43 != null) {
                        radioButton43.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "4")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding102 = this$0.get_binding();
                    RadioButton radioButton44 = fragmentTeacherSurveyQuestionsBinding102 != null ? fragmentTeacherSurveyQuestionsBinding102.option5 : null;
                    if (radioButton44 != null) {
                        radioButton44.setChecked(true);
                    }
                }
                ArrayList<SurveyQuestion> arrayList37 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList37);
                ArrayList<String> option19 = arrayList37.get(this$0.i).getOption();
                Intrinsics.checkNotNull(option19);
                if (option19.size() == 2) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding103 = this$0.get_binding();
                    RadioButton radioButton45 = fragmentTeacherSurveyQuestionsBinding103 != null ? fragmentTeacherSurveyQuestionsBinding103.option1 : null;
                    if (radioButton45 != null) {
                        radioButton45.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding104 = this$0.get_binding();
                    RadioButton radioButton46 = fragmentTeacherSurveyQuestionsBinding104 != null ? fragmentTeacherSurveyQuestionsBinding104.option2 : null;
                    if (radioButton46 != null) {
                        radioButton46.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding105 = this$0.get_binding();
                    RadioButton radioButton47 = fragmentTeacherSurveyQuestionsBinding105 != null ? fragmentTeacherSurveyQuestionsBinding105.option3 : null;
                    if (radioButton47 != null) {
                        radioButton47.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding106 = this$0.get_binding();
                    RadioButton radioButton48 = fragmentTeacherSurveyQuestionsBinding106 != null ? fragmentTeacherSurveyQuestionsBinding106.option4 : null;
                    if (radioButton48 != null) {
                        radioButton48.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding107 = this$0.get_binding();
                    RadioButton radioButton49 = fragmentTeacherSurveyQuestionsBinding107 != null ? fragmentTeacherSurveyQuestionsBinding107.option5 : null;
                    if (radioButton49 != null) {
                        radioButton49.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding108 = this$0.get_binding();
                    RadioButton radioButton50 = fragmentTeacherSurveyQuestionsBinding108 != null ? fragmentTeacherSurveyQuestionsBinding108.option1 : null;
                    if (radioButton50 != null) {
                        ArrayList<SurveyQuestion> arrayList38 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList38);
                        ArrayList<String> option20 = arrayList38.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option20);
                        String str15 = option20.get(0);
                        Intrinsics.checkNotNullExpressionValue(str15, "surveyResponse!![i].option!![0]");
                        radioButton50.setText(this$0.convertHtmlToString(str15));
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding109 = this$0.get_binding();
                    RadioButton radioButton51 = fragmentTeacherSurveyQuestionsBinding109 != null ? fragmentTeacherSurveyQuestionsBinding109.option2 : null;
                    if (radioButton51 != null) {
                        ArrayList<SurveyQuestion> arrayList39 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList39);
                        ArrayList<String> option21 = arrayList39.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option21);
                        String str16 = option21.get(1);
                        Intrinsics.checkNotNullExpressionValue(str16, "surveyResponse!![i].option!![1]");
                        radioButton51.setText(this$0.convertHtmlToString(str16));
                    }
                } else {
                    ArrayList<SurveyQuestion> arrayList40 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList40);
                    ArrayList<String> option22 = arrayList40.get(this$0.i).getOption();
                    Intrinsics.checkNotNull(option22);
                    if (option22.size() == 3) {
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding110 = this$0.get_binding();
                        RadioButton radioButton52 = fragmentTeacherSurveyQuestionsBinding110 != null ? fragmentTeacherSurveyQuestionsBinding110.option1 : null;
                        if (radioButton52 != null) {
                            radioButton52.setVisibility(0);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding111 = this$0.get_binding();
                        RadioButton radioButton53 = fragmentTeacherSurveyQuestionsBinding111 != null ? fragmentTeacherSurveyQuestionsBinding111.option2 : null;
                        if (radioButton53 != null) {
                            radioButton53.setVisibility(0);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding112 = this$0.get_binding();
                        RadioButton radioButton54 = fragmentTeacherSurveyQuestionsBinding112 != null ? fragmentTeacherSurveyQuestionsBinding112.option3 : null;
                        if (radioButton54 != null) {
                            radioButton54.setVisibility(0);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding113 = this$0.get_binding();
                        RadioButton radioButton55 = fragmentTeacherSurveyQuestionsBinding113 != null ? fragmentTeacherSurveyQuestionsBinding113.option4 : null;
                        if (radioButton55 != null) {
                            radioButton55.setVisibility(8);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding114 = this$0.get_binding();
                        RadioButton radioButton56 = fragmentTeacherSurveyQuestionsBinding114 != null ? fragmentTeacherSurveyQuestionsBinding114.option5 : null;
                        if (radioButton56 != null) {
                            radioButton56.setVisibility(8);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding115 = this$0.get_binding();
                        RadioButton radioButton57 = fragmentTeacherSurveyQuestionsBinding115 != null ? fragmentTeacherSurveyQuestionsBinding115.option1 : null;
                        if (radioButton57 != null) {
                            ArrayList<SurveyQuestion> arrayList41 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList41);
                            ArrayList<String> option23 = arrayList41.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option23);
                            String str17 = option23.get(0);
                            Intrinsics.checkNotNullExpressionValue(str17, "surveyResponse!![i].option!![0]");
                            radioButton57.setText(this$0.convertHtmlToString(str17));
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding116 = this$0.get_binding();
                        RadioButton radioButton58 = fragmentTeacherSurveyQuestionsBinding116 != null ? fragmentTeacherSurveyQuestionsBinding116.option2 : null;
                        if (radioButton58 != null) {
                            ArrayList<SurveyQuestion> arrayList42 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList42);
                            ArrayList<String> option24 = arrayList42.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option24);
                            String str18 = option24.get(1);
                            Intrinsics.checkNotNullExpressionValue(str18, "surveyResponse!![i].option!![1]");
                            radioButton58.setText(this$0.convertHtmlToString(str18));
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding117 = this$0.get_binding();
                        RadioButton radioButton59 = fragmentTeacherSurveyQuestionsBinding117 != null ? fragmentTeacherSurveyQuestionsBinding117.option3 : null;
                        if (radioButton59 != null) {
                            ArrayList<SurveyQuestion> arrayList43 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList43);
                            ArrayList<String> option25 = arrayList43.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option25);
                            String str19 = option25.get(2);
                            Intrinsics.checkNotNullExpressionValue(str19, "surveyResponse!![i].option!![2]");
                            radioButton59.setText(this$0.convertHtmlToString(str19));
                        }
                    } else {
                        ArrayList<SurveyQuestion> arrayList44 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList44);
                        ArrayList<String> option26 = arrayList44.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option26);
                        if (option26.size() == 4) {
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding118 = this$0.get_binding();
                            RadioButton radioButton60 = fragmentTeacherSurveyQuestionsBinding118 != null ? fragmentTeacherSurveyQuestionsBinding118.option1 : null;
                            if (radioButton60 != null) {
                                radioButton60.setVisibility(0);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding119 = this$0.get_binding();
                            RadioButton radioButton61 = fragmentTeacherSurveyQuestionsBinding119 != null ? fragmentTeacherSurveyQuestionsBinding119.option2 : null;
                            if (radioButton61 != null) {
                                radioButton61.setVisibility(0);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding120 = this$0.get_binding();
                            RadioButton radioButton62 = fragmentTeacherSurveyQuestionsBinding120 != null ? fragmentTeacherSurveyQuestionsBinding120.option3 : null;
                            if (radioButton62 != null) {
                                radioButton62.setVisibility(0);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding121 = this$0.get_binding();
                            RadioButton radioButton63 = fragmentTeacherSurveyQuestionsBinding121 != null ? fragmentTeacherSurveyQuestionsBinding121.option4 : null;
                            if (radioButton63 != null) {
                                radioButton63.setVisibility(0);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding122 = this$0.get_binding();
                            RadioButton radioButton64 = fragmentTeacherSurveyQuestionsBinding122 != null ? fragmentTeacherSurveyQuestionsBinding122.option5 : null;
                            if (radioButton64 != null) {
                                radioButton64.setVisibility(8);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding123 = this$0.get_binding();
                            RadioButton radioButton65 = fragmentTeacherSurveyQuestionsBinding123 != null ? fragmentTeacherSurveyQuestionsBinding123.option1 : null;
                            if (radioButton65 != null) {
                                ArrayList<SurveyQuestion> arrayList45 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList45);
                                ArrayList<String> option27 = arrayList45.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option27);
                                String str20 = option27.get(0);
                                Intrinsics.checkNotNullExpressionValue(str20, "surveyResponse!![i].option!![0]");
                                radioButton65.setText(this$0.convertHtmlToString(str20));
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding124 = this$0.get_binding();
                            RadioButton radioButton66 = fragmentTeacherSurveyQuestionsBinding124 != null ? fragmentTeacherSurveyQuestionsBinding124.option2 : null;
                            if (radioButton66 != null) {
                                ArrayList<SurveyQuestion> arrayList46 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList46);
                                ArrayList<String> option28 = arrayList46.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option28);
                                String str21 = option28.get(1);
                                Intrinsics.checkNotNullExpressionValue(str21, "surveyResponse!![i].option!![1]");
                                radioButton66.setText(this$0.convertHtmlToString(str21));
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding125 = this$0.get_binding();
                            RadioButton radioButton67 = fragmentTeacherSurveyQuestionsBinding125 != null ? fragmentTeacherSurveyQuestionsBinding125.option3 : null;
                            if (radioButton67 != null) {
                                ArrayList<SurveyQuestion> arrayList47 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList47);
                                ArrayList<String> option29 = arrayList47.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option29);
                                String str22 = option29.get(2);
                                Intrinsics.checkNotNullExpressionValue(str22, "surveyResponse!![i].option!![2]");
                                radioButton67.setText(this$0.convertHtmlToString(str22));
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding126 = this$0.get_binding();
                            RadioButton radioButton68 = fragmentTeacherSurveyQuestionsBinding126 != null ? fragmentTeacherSurveyQuestionsBinding126.option4 : null;
                            if (radioButton68 != null) {
                                ArrayList<SurveyQuestion> arrayList48 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList48);
                                ArrayList<String> option30 = arrayList48.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option30);
                                String str23 = option30.get(3);
                                Intrinsics.checkNotNullExpressionValue(str23, "surveyResponse!![i].option!![3]");
                                radioButton68.setText(this$0.convertHtmlToString(str23));
                            }
                        } else {
                            ArrayList<SurveyQuestion> arrayList49 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList49);
                            ArrayList<String> option31 = arrayList49.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option31);
                            if (option31.size() == 5) {
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding127 = this$0.get_binding();
                                RadioButton radioButton69 = fragmentTeacherSurveyQuestionsBinding127 != null ? fragmentTeacherSurveyQuestionsBinding127.option1 : null;
                                if (radioButton69 != null) {
                                    radioButton69.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding128 = this$0.get_binding();
                                RadioButton radioButton70 = fragmentTeacherSurveyQuestionsBinding128 != null ? fragmentTeacherSurveyQuestionsBinding128.option2 : null;
                                if (radioButton70 != null) {
                                    radioButton70.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding129 = this$0.get_binding();
                                RadioButton radioButton71 = fragmentTeacherSurveyQuestionsBinding129 != null ? fragmentTeacherSurveyQuestionsBinding129.option3 : null;
                                if (radioButton71 != null) {
                                    radioButton71.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding130 = this$0.get_binding();
                                RadioButton radioButton72 = fragmentTeacherSurveyQuestionsBinding130 != null ? fragmentTeacherSurveyQuestionsBinding130.option4 : null;
                                if (radioButton72 != null) {
                                    radioButton72.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding131 = this$0.get_binding();
                                RadioButton radioButton73 = fragmentTeacherSurveyQuestionsBinding131 != null ? fragmentTeacherSurveyQuestionsBinding131.option5 : null;
                                if (radioButton73 != null) {
                                    radioButton73.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding132 = this$0.get_binding();
                                RadioButton radioButton74 = fragmentTeacherSurveyQuestionsBinding132 != null ? fragmentTeacherSurveyQuestionsBinding132.option1 : null;
                                if (radioButton74 != null) {
                                    ArrayList<SurveyQuestion> arrayList50 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList50);
                                    ArrayList<String> option32 = arrayList50.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option32);
                                    String str24 = option32.get(0);
                                    Intrinsics.checkNotNullExpressionValue(str24, "surveyResponse!![i].option!![0]");
                                    radioButton74.setText(this$0.convertHtmlToString(str24));
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding133 = this$0.get_binding();
                                RadioButton radioButton75 = fragmentTeacherSurveyQuestionsBinding133 != null ? fragmentTeacherSurveyQuestionsBinding133.option2 : null;
                                if (radioButton75 != null) {
                                    ArrayList<SurveyQuestion> arrayList51 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList51);
                                    ArrayList<String> option33 = arrayList51.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option33);
                                    String str25 = option33.get(1);
                                    Intrinsics.checkNotNullExpressionValue(str25, "surveyResponse!![i].option!![1]");
                                    radioButton75.setText(this$0.convertHtmlToString(str25));
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding134 = this$0.get_binding();
                                RadioButton radioButton76 = fragmentTeacherSurveyQuestionsBinding134 != null ? fragmentTeacherSurveyQuestionsBinding134.option3 : null;
                                if (radioButton76 != null) {
                                    ArrayList<SurveyQuestion> arrayList52 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList52);
                                    ArrayList<String> option34 = arrayList52.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option34);
                                    String str26 = option34.get(2);
                                    Intrinsics.checkNotNullExpressionValue(str26, "surveyResponse!![i].option!![2]");
                                    radioButton76.setText(this$0.convertHtmlToString(str26));
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding135 = this$0.get_binding();
                                RadioButton radioButton77 = fragmentTeacherSurveyQuestionsBinding135 != null ? fragmentTeacherSurveyQuestionsBinding135.option4 : null;
                                if (radioButton77 != null) {
                                    ArrayList<SurveyQuestion> arrayList53 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList53);
                                    ArrayList<String> option35 = arrayList53.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option35);
                                    String str27 = option35.get(3);
                                    Intrinsics.checkNotNullExpressionValue(str27, "surveyResponse!![i].option!![3]");
                                    radioButton77.setText(this$0.convertHtmlToString(str27));
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding136 = this$0.get_binding();
                                RadioButton radioButton78 = fragmentTeacherSurveyQuestionsBinding136 != null ? fragmentTeacherSurveyQuestionsBinding136.option5 : null;
                                if (radioButton78 != null) {
                                    ArrayList<SurveyQuestion> arrayList54 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList54);
                                    ArrayList<String> option36 = arrayList54.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option36);
                                    String str28 = option36.get(4);
                                    Intrinsics.checkNotNullExpressionValue(str28, "surveyResponse!![i].option!![4]");
                                    radioButton78.setText(this$0.convertHtmlToString(str28));
                                }
                            }
                        }
                    }
                }
            } else {
                ArrayList<SurveyQuestion> arrayList55 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList55);
                if (Intrinsics.areEqual(arrayList55.get(this$0.i).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                    if (!Intrinsics.areEqual(this$0.surveyAnswers.get(this$0.i), "")) {
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding137 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding137 != null && (textInputEditText2 = fragmentTeacherSurveyQuestionsBinding137.etDescriptive) != null) {
                            textInputEditText2.setText(this$0.surveyAnswers.get(this$0.i));
                            Unit unit7 = Unit.INSTANCE;
                        }
                    } else {
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding138 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding138 != null && (textInputEditText = fragmentTeacherSurveyQuestionsBinding138.etDescriptive) != null) {
                            textInputEditText.setText("");
                            Unit unit8 = Unit.INSTANCE;
                        }
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding139 = this$0.get_binding();
                    TextView textView21 = fragmentTeacherSurveyQuestionsBinding139 != null ? fragmentTeacherSurveyQuestionsBinding139.teacherSurveyQuestionNo : null;
                    if (textView21 != null) {
                        textView21.setText("Question " + (this$0.i + 1) + " (Descriptive)");
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding140 = this$0.get_binding();
                    LinearLayout linearLayout9 = fragmentTeacherSurveyQuestionsBinding140 != null ? fragmentTeacherSurveyQuestionsBinding140.descriptiveAnswerLyt : null;
                    if (linearLayout9 != null) {
                        linearLayout9.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding141 = this$0.get_binding();
                    LinearLayout linearLayout10 = fragmentTeacherSurveyQuestionsBinding141 != null ? fragmentTeacherSurveyQuestionsBinding141.multipleAnswerLyt : null;
                    if (linearLayout10 != null) {
                        linearLayout10.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding142 = this$0.get_binding();
                    TextView textView22 = fragmentTeacherSurveyQuestionsBinding142 != null ? fragmentTeacherSurveyQuestionsBinding142.teacherSurveyQuestion : null;
                    if (textView22 != null) {
                        ArrayList<SurveyQuestion> arrayList56 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList56);
                        String question6 = arrayList56.get(this$0.i).getQuestion();
                        Intrinsics.checkNotNull(question6);
                        textView22.setText("Q ) " + this$0.convertHtmlToString(question6));
                    }
                }
            }
        }
        System.out.println((Object) "yo");
        System.out.println(this$0.i);
        System.out.println((Object) "yo");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x005f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0076  */
    /* JADX WARN: Code duplicated, block: B:141:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:143:0x0303  */
    /* JADX WARN: Code duplicated, block: B:145:0x031d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0329  */
    /* JADX WARN: Code duplicated, block: B:148:0x0381  */
    /* JADX WARN: Code duplicated, block: B:150:0x0396  */
    /* JADX WARN: Code duplicated, block: B:151:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:153:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:154:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:160:0x0458  */
    /* JADX WARN: Code duplicated, block: B:162:0x0467  */
    /* JADX WARN: Code duplicated, block: B:164:0x047e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0488  */
    /* JADX WARN: Code duplicated, block: B:167:0x049f  */
    /* JADX WARN: Code duplicated, block: B:168:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:170:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:172:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:175:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:19:0x0088  */
    /* JADX WARN: Code duplicated, block: B:21:0x008b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0091  */
    /* JADX WARN: Code duplicated, block: B:232:0x0668  */
    /* JADX WARN: Code duplicated, block: B:234:0x0671  */
    /* JADX WARN: Code duplicated, block: B:236:0x068b  */
    /* JADX WARN: Code duplicated, block: B:238:0x0697  */
    /* JADX WARN: Code duplicated, block: B:239:0x070a  */
    /* JADX WARN: Code duplicated, block: B:241:0x071f  */
    /* JADX WARN: Code duplicated, block: B:242:0x0756  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:307:0x0443 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x07a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00da  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:69:0x0106  */
    /* JADX WARN: Code duplicated, block: B:71:0x0109  */
    /* JADX WARN: Code duplicated, block: B:72:0x010e  */
    /* JADX WARN: Code duplicated, block: B:74:0x011a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0131  */
    /* JADX WARN: Code duplicated, block: B:77:0x013d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0154  */
    /* JADX WARN: Code duplicated, block: B:81:0x015e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0167  */
    /* JADX WARN: Code duplicated, block: B:8:0x0050  */
    /* JADX WARN: Instruction removed from duplicated block: B:147:0x0329, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:150:0x0396, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:154:0x03f9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:238:0x0697, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:241:0x071f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:242:0x0756, please report this as an issue */
    public static final void setUp$lambda$4(CourseSurveyQuestionFragment this$0, View view) {
        int i;
        ArrayList<SurveyQuestion> arrayList;
        ArrayList<SurveyQuestion> arrayList2;
        ArrayList<SurveyQuestion> arrayList3;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding;
        Editable text;
        TextInputEditText textInputEditText;
        ArrayList<SurveyQuestion> arrayList4;
        int size;
        int i2;
        ArrayList<SurveyQuestion> arrayList5;
        ArrayList<SurveyQuestion> arrayList6;
        MaterialButton materialButton;
        TextInputEditText textInputEditText2;
        TextInputEditText textInputEditText3;
        MaterialButton materialButton2;
        TextInputEditText textInputEditText4;
        MaterialButton materialButton3;
        int i3;
        ArrayList<SurveyQuestion> arrayList7;
        ArrayList<SurveyQuestion> arrayList8;
        ArrayList<SurveyQuestion> arrayList9;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding2;
        Editable text2;
        TextInputEditText textInputEditText5;
        ArrayList<SurveyQuestion> arrayList10;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding3;
        boolean z;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding4;
        boolean z2;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding5;
        boolean z3;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding6;
        boolean z4;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding7;
        boolean z5;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding8;
        boolean z6;
        RadioButton radioButton;
        RadioButton radioButton2;
        RadioButton radioButton3;
        RadioButton radioButton4;
        RadioButton radioButton5;
        RadioButton radioButton6;
        int size2;
        int i4;
        ArrayList<SurveyQuestion> arrayList11;
        ArrayList<SurveyQuestion> arrayList12;
        ArrayList<SurveyQuestion> arrayList13;
        MaterialButton materialButton4;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.submitAnswer.clear();
        System.out.println((Object) "aeiou");
        System.out.println((Object) this$0.option);
        System.out.println((Object) "aeiou");
        int i5 = 0;
        this$0.mandatoryFlag = false;
        if (!Intrinsics.areEqual(this$0.teacherId, "")) {
            if (this$0.i == 0) {
                ArrayList<SurveyQuestion> arrayList14 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList14);
                if (arrayList14.size() - 2 != 1) {
                    i3 = this$0.i;
                    arrayList7 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList7);
                    if (i3 == arrayList7.size() - 3) {
                        arrayList10 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList10);
                        if (Intrinsics.areEqual(arrayList10.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                            fragmentTeacherSurveyQuestionsBinding3 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding3 == null && (radioButton6 = fragmentTeacherSurveyQuestionsBinding3.option1) != null && radioButton6.isChecked()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                this$0.option = "0";
                            } else {
                                fragmentTeacherSurveyQuestionsBinding4 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding4 == null && (radioButton5 = fragmentTeacherSurveyQuestionsBinding4.option2) != null && radioButton5.isChecked()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    this$0.option = StudentLeaveAdapter.LEAVE_TYPE_ADVANCE;
                                } else {
                                    fragmentTeacherSurveyQuestionsBinding5 = this$0.get_binding();
                                    if (fragmentTeacherSurveyQuestionsBinding5 == null && (radioButton4 = fragmentTeacherSurveyQuestionsBinding5.option3) != null && radioButton4.isChecked()) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        this$0.option = "2";
                                    } else {
                                        fragmentTeacherSurveyQuestionsBinding6 = this$0.get_binding();
                                        if (fragmentTeacherSurveyQuestionsBinding6 == null && (radioButton3 = fragmentTeacherSurveyQuestionsBinding6.option4) != null && radioButton3.isChecked()) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (z4) {
                                            this$0.option = ExifInterface.GPS_MEASUREMENT_3D;
                                        } else {
                                            fragmentTeacherSurveyQuestionsBinding7 = this$0.get_binding();
                                            if (fragmentTeacherSurveyQuestionsBinding7 == null && (radioButton2 = fragmentTeacherSurveyQuestionsBinding7.option5) != null && radioButton2.isChecked()) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            if (z5) {
                                                this$0.option = "4";
                                            } else {
                                                fragmentTeacherSurveyQuestionsBinding8 = this$0.get_binding();
                                                if (fragmentTeacherSurveyQuestionsBinding8 == null && (radioButton = fragmentTeacherSurveyQuestionsBinding8.option6) != null && radioButton.isChecked()) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                if (z6) {
                                                    this$0.option = "5";
                                                } else {
                                                    this$0.option = "";
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            this$0.surveyAnswers.set(this$0.i, this$0.option);
                        } else {
                            arrayList8 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList8);
                            if (Intrinsics.areEqual(arrayList8.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                                this$0.surveyAnswers.set(this$0.i, this$0.option);
                                this$0.option = "";
                            } else {
                                arrayList9 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList9);
                                if (Intrinsics.areEqual(arrayList9.get(this$0.i).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                                    List<String> list = this$0.surveyAnswers;
                                    int i6 = this$0.i;
                                    fragmentTeacherSurveyQuestionsBinding2 = this$0.get_binding();
                                    if (fragmentTeacherSurveyQuestionsBinding2 != null || (textInputEditText5 = fragmentTeacherSurveyQuestionsBinding2.etDescriptive) == null) {
                                        text2 = null;
                                    } else {
                                        text2 = textInputEditText5.getText();
                                    }
                                    list.set(i6, String.valueOf(text2));
                                }
                            }
                        }
                    } else {
                        arrayList8 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList8);
                        if (Intrinsics.areEqual(arrayList8.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                            this$0.surveyAnswers.set(this$0.i, this$0.option);
                            this$0.option = "";
                        } else {
                            arrayList9 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList9);
                            if (Intrinsics.areEqual(arrayList9.get(this$0.i).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                                List<String> list2 = this$0.surveyAnswers;
                                int i7 = this$0.i;
                                fragmentTeacherSurveyQuestionsBinding2 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding2 != null) {
                                    text2 = null;
                                } else {
                                    text2 = null;
                                }
                                list2.set(i7, String.valueOf(text2));
                            }
                        }
                    }
                }
            } else {
                i3 = this$0.i;
                arrayList7 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList7);
                if (i3 == arrayList7.size() - 3) {
                    arrayList10 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList10);
                    if (Intrinsics.areEqual(arrayList10.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                        fragmentTeacherSurveyQuestionsBinding3 = this$0.get_binding();
                        if (fragmentTeacherSurveyQuestionsBinding3 == null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            this$0.option = "0";
                        } else {
                            fragmentTeacherSurveyQuestionsBinding4 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding4 == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                this$0.option = StudentLeaveAdapter.LEAVE_TYPE_ADVANCE;
                            } else {
                                fragmentTeacherSurveyQuestionsBinding5 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding5 == null) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    this$0.option = "2";
                                } else {
                                    fragmentTeacherSurveyQuestionsBinding6 = this$0.get_binding();
                                    if (fragmentTeacherSurveyQuestionsBinding6 == null) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        this$0.option = ExifInterface.GPS_MEASUREMENT_3D;
                                    } else {
                                        fragmentTeacherSurveyQuestionsBinding7 = this$0.get_binding();
                                        if (fragmentTeacherSurveyQuestionsBinding7 == null) {
                                            z5 = false;
                                        } else {
                                            z5 = false;
                                        }
                                        if (z5) {
                                            this$0.option = "4";
                                        } else {
                                            fragmentTeacherSurveyQuestionsBinding8 = this$0.get_binding();
                                            if (fragmentTeacherSurveyQuestionsBinding8 == null) {
                                                z6 = false;
                                            } else {
                                                z6 = false;
                                            }
                                            if (z6) {
                                                this$0.option = "5";
                                            } else {
                                                this$0.option = "";
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        this$0.surveyAnswers.set(this$0.i, this$0.option);
                    } else {
                        arrayList8 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList8);
                        if (Intrinsics.areEqual(arrayList8.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                            this$0.surveyAnswers.set(this$0.i, this$0.option);
                            this$0.option = "";
                        } else {
                            arrayList9 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList9);
                            if (Intrinsics.areEqual(arrayList9.get(this$0.i).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                                List<String> list3 = this$0.surveyAnswers;
                                int i8 = this$0.i;
                                fragmentTeacherSurveyQuestionsBinding2 = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding2 != null) {
                                    text2 = null;
                                } else {
                                    text2 = null;
                                }
                                list3.set(i8, String.valueOf(text2));
                            }
                        }
                    }
                } else {
                    arrayList8 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList8);
                    if (Intrinsics.areEqual(arrayList8.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                        this$0.surveyAnswers.set(this$0.i, this$0.option);
                        this$0.option = "";
                    } else {
                        arrayList9 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList9);
                        if (Intrinsics.areEqual(arrayList9.get(this$0.i).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                            List<String> list4 = this$0.surveyAnswers;
                            int i9 = this$0.i;
                            fragmentTeacherSurveyQuestionsBinding2 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding2 != null) {
                                text2 = null;
                            } else {
                                text2 = null;
                            }
                            list4.set(i9, String.valueOf(text2));
                        }
                    }
                }
            }
            System.out.println(this$0.surveyAnswers);
            if (this$0.i == 0) {
                ArrayList<SurveyQuestion> arrayList15 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList15);
                if (arrayList15.size() - 2 == 1) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding9 = this$0.get_binding();
                    MaterialButton materialButton5 = fragmentTeacherSurveyQuestionsBinding9 != null ? fragmentTeacherSurveyQuestionsBinding9.backBtn : null;
                    if (materialButton5 != null) {
                        materialButton5.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding10 = this$0.get_binding();
                    MaterialButton materialButton6 = fragmentTeacherSurveyQuestionsBinding10 != null ? fragmentTeacherSurveyQuestionsBinding10.nextBtn : null;
                    if (materialButton6 != null) {
                        materialButton6.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding11 = this$0.get_binding();
                    TextView textView = fragmentTeacherSurveyQuestionsBinding11 != null ? fragmentTeacherSurveyQuestionsBinding11.questionTv : null;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding12 = this$0.get_binding();
                    MaterialButton materialButton7 = fragmentTeacherSurveyQuestionsBinding12 != null ? fragmentTeacherSurveyQuestionsBinding12.finishBtn : null;
                    if (materialButton7 != null) {
                        materialButton7.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding13 = this$0.get_binding();
                    LinearLayout linearLayout = fragmentTeacherSurveyQuestionsBinding13 != null ? fragmentTeacherSurveyQuestionsBinding13.finalQuestionsLyt : null;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(0);
                    }
                    ArrayList<SurveyQuestion> arrayList16 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList16);
                    if (Intrinsics.areEqual(arrayList16.get(0).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE) && !Intrinsics.areEqual(this$0.surveyAnswers.get(0), "")) {
                        HashMap<String, String> map = this$0.submitAnswer;
                        ArrayList<SurveyQuestion> arrayList17 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList17);
                        String str = "Option[" + arrayList17.get(0).getQid() + "]";
                        ArrayList<SurveyQuestion> arrayList18 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList18);
                        ArrayList<String> id = arrayList18.get(0).getId();
                        Intrinsics.checkNotNull(id);
                        String str2 = id.get(Integer.parseInt(this$0.surveyAnswers.get(0)));
                        Intrinsics.checkNotNullExpressionValue(str2, "surveyResponse!![0].id!![surveyAnswers[0].toInt()]");
                        map.put(str, str2);
                    } else {
                        ArrayList<SurveyQuestion> arrayList19 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList19);
                        if (Intrinsics.areEqual(arrayList19.get(0).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                            HashMap<String, String> map2 = this$0.submitAnswer;
                            ArrayList<SurveyQuestion> arrayList20 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList20);
                            map2.put("Option[" + arrayList20.get(0).getQid() + "]", this$0.surveyAnswers.get(0));
                            System.out.println((Object) this$0.surveyAnswers.get(0));
                        } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(0), "")) {
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding14 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding14 != null && (materialButton4 = fragmentTeacherSurveyQuestionsBinding14.finishBtn) != null) {
                                ToastExtKt.showSuccessToast(materialButton4, "You have to complete all Mandatory questions to complete the survey.");
                            }
                        } else {
                            HashMap<String, String> map3 = this$0.submitAnswer;
                            ArrayList<SurveyQuestion> arrayList21 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList21);
                            String str3 = "Option[" + arrayList21.get(0).getQid() + "]";
                            ArrayList<SurveyQuestion> arrayList22 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList22);
                            ArrayList<String> id2 = arrayList22.get(0).getId();
                            Intrinsics.checkNotNull(id2);
                            String str4 = id2.get(Integer.parseInt(this$0.surveyAnswers.get(0)));
                            Intrinsics.checkNotNullExpressionValue(str4, "surveyResponse!![0].id!![surveyAnswers[0].toInt()]");
                            map3.put(str3, str4);
                        }
                    }
                } else {
                    size2 = this$0.surveyAnswers.size();
                    for (i4 = 0; i4 < size2; i4++) {
                        System.out.println(i4);
                        arrayList11 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList11);
                        if (Intrinsics.areEqual(arrayList11.get(i4).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                            if (!Intrinsics.areEqual(this$0.surveyAnswers.get(i4), "")) {
                                System.out.println((Object) "surveyanswer");
                                System.out.println((Object) "surveyanswer");
                                HashMap<String, String> map4 = this$0.submitAnswer;
                                ArrayList<SurveyQuestion> arrayList23 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList23);
                                String str5 = "Option[" + arrayList23.get(i4).getQid() + "]";
                                ArrayList<SurveyQuestion> arrayList24 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList24);
                                ArrayList<String> id3 = arrayList24.get(i4).getId();
                                Intrinsics.checkNotNull(id3);
                                String str6 = id3.get(Integer.parseInt(this$0.surveyAnswers.get(i4)));
                                Intrinsics.checkNotNullExpressionValue(str6, "surveyResponse!![i].id!![surveyAnswers[i].toInt()]");
                                map4.put(str5, str6);
                            }
                        } else {
                            arrayList12 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList12);
                            if (Intrinsics.areEqual(arrayList12.get(i4).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                                HashMap<String, String> map5 = this$0.submitAnswer;
                                ArrayList<SurveyQuestion> arrayList25 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList25);
                                map5.put("Option[" + arrayList25.get(i4).getQid() + "]", this$0.surveyAnswers.get(i4));
                                System.out.println((Object) this$0.surveyAnswers.get(i4));
                            } else {
                                arrayList13 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList13);
                                if (Intrinsics.areEqual(arrayList13.get(i4).getType(), "2")) {
                                    this$0.submitAnswer.put("DescriptiveAnswer[9][answer]", "gvhhgvghgh");
                                    System.out.println((Object) this$0.surveyAnswers.get(i4));
                                } else {
                                    HashMap<String, String> map6 = this$0.submitAnswer;
                                    ArrayList<SurveyQuestion> arrayList26 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList26);
                                    String str7 = "Option[" + arrayList26.get(i4).getQid() + "]";
                                    ArrayList<SurveyQuestion> arrayList27 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList27);
                                    ArrayList<String> id4 = arrayList27.get(i4).getId();
                                    Intrinsics.checkNotNull(id4);
                                    String str8 = id4.get(Integer.parseInt(this$0.surveyAnswers.get(i4)));
                                    Intrinsics.checkNotNullExpressionValue(str8, "surveyResponse!![i].id!![surveyAnswers[i].toInt()]");
                                    map6.put(str7, str8);
                                }
                            }
                        }
                    }
                }
            } else {
                size2 = this$0.surveyAnswers.size();
                while (i4 < size2) {
                    System.out.println(i4);
                    arrayList11 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList11);
                    if (Intrinsics.areEqual(arrayList11.get(i4).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                        if (!Intrinsics.areEqual(this$0.surveyAnswers.get(i4), "")) {
                            System.out.println((Object) "surveyanswer");
                            System.out.println((Object) "surveyanswer");
                            HashMap<String, String> map7 = this$0.submitAnswer;
                            ArrayList<SurveyQuestion> arrayList28 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList28);
                            String str9 = "Option[" + arrayList28.get(i4).getQid() + "]";
                            ArrayList<SurveyQuestion> arrayList29 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList29);
                            ArrayList<String> id5 = arrayList29.get(i4).getId();
                            Intrinsics.checkNotNull(id5);
                            String str10 = id5.get(Integer.parseInt(this$0.surveyAnswers.get(i4)));
                            Intrinsics.checkNotNullExpressionValue(str10, "surveyResponse!![i].id!![surveyAnswers[i].toInt()]");
                            map7.put(str9, str10);
                        }
                    } else {
                        arrayList12 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList12);
                        if (Intrinsics.areEqual(arrayList12.get(i4).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                            HashMap<String, String> map8 = this$0.submitAnswer;
                            ArrayList<SurveyQuestion> arrayList210 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList210);
                            map8.put("Option[" + arrayList210.get(i4).getQid() + "]", this$0.surveyAnswers.get(i4));
                            System.out.println((Object) this$0.surveyAnswers.get(i4));
                        } else {
                            arrayList13 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList13);
                            if (Intrinsics.areEqual(arrayList13.get(i4).getType(), "2")) {
                                this$0.submitAnswer.put("DescriptiveAnswer[9][answer]", "gvhhgvghgh");
                                System.out.println((Object) this$0.surveyAnswers.get(i4));
                            } else {
                                HashMap<String, String> map9 = this$0.submitAnswer;
                                ArrayList<SurveyQuestion> arrayList211 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList211);
                                String str11 = "Option[" + arrayList211.get(i4).getQid() + "]";
                                ArrayList<SurveyQuestion> arrayList212 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList212);
                                ArrayList<String> id6 = arrayList212.get(i4).getId();
                                Intrinsics.checkNotNull(id6);
                                String str12 = id6.get(Integer.parseInt(this$0.surveyAnswers.get(i4)));
                                Intrinsics.checkNotNullExpressionValue(str12, "surveyResponse!![i].id!![surveyAnswers[i].toInt()]");
                                map9.put(str11, str12);
                            }
                        }
                    }
                }
            }
        } else {
            if (this$0.i == 0) {
                ArrayList<SurveyQuestion> arrayList30 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList30);
                if (arrayList30.size() - 2 != 1) {
                    i = this$0.i;
                    arrayList = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList);
                    if (i == arrayList.size() - 3) {
                        arrayList4 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList4);
                        if (Intrinsics.areEqual(arrayList4.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                            this$0.surveyAnswers.set(this$0.i, this$0.option);
                        } else {
                            arrayList2 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList2);
                            if (Intrinsics.areEqual(arrayList2.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                                this$0.surveyAnswers.set(this$0.i, this$0.option);
                                this$0.option = "";
                            } else {
                                arrayList3 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList3);
                                if (Intrinsics.areEqual(arrayList3.get(this$0.i).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                                    List<String> list5 = this$0.surveyAnswers;
                                    int i10 = this$0.i;
                                    fragmentTeacherSurveyQuestionsBinding = this$0.get_binding();
                                    if (fragmentTeacherSurveyQuestionsBinding != null || (textInputEditText = fragmentTeacherSurveyQuestionsBinding.etDescriptive) == null) {
                                        text = null;
                                    } else {
                                        text = textInputEditText.getText();
                                    }
                                    list5.set(i10, String.valueOf(text));
                                }
                            }
                        }
                    } else {
                        arrayList2 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList2);
                        if (Intrinsics.areEqual(arrayList2.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                            this$0.surveyAnswers.set(this$0.i, this$0.option);
                            this$0.option = "";
                        } else {
                            arrayList3 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList3);
                            if (Intrinsics.areEqual(arrayList3.get(this$0.i).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                                List<String> list6 = this$0.surveyAnswers;
                                int i11 = this$0.i;
                                fragmentTeacherSurveyQuestionsBinding = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding != null) {
                                    text = null;
                                } else {
                                    text = null;
                                }
                                list6.set(i11, String.valueOf(text));
                            }
                        }
                    }
                }
            } else {
                i = this$0.i;
                arrayList = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList);
                if (i == arrayList.size() - 3) {
                    arrayList4 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList4);
                    if (Intrinsics.areEqual(arrayList4.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                        this$0.surveyAnswers.set(this$0.i, this$0.option);
                    } else {
                        arrayList2 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList2);
                        if (Intrinsics.areEqual(arrayList2.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                            this$0.surveyAnswers.set(this$0.i, this$0.option);
                            this$0.option = "";
                        } else {
                            arrayList3 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList3);
                            if (Intrinsics.areEqual(arrayList3.get(this$0.i).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                                List<String> list7 = this$0.surveyAnswers;
                                int i12 = this$0.i;
                                fragmentTeacherSurveyQuestionsBinding = this$0.get_binding();
                                if (fragmentTeacherSurveyQuestionsBinding != null) {
                                    text = null;
                                } else {
                                    text = null;
                                }
                                list7.set(i12, String.valueOf(text));
                            }
                        }
                    }
                } else {
                    arrayList2 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList2);
                    if (Intrinsics.areEqual(arrayList2.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                        this$0.surveyAnswers.set(this$0.i, this$0.option);
                        this$0.option = "";
                    } else {
                        arrayList3 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList3);
                        if (Intrinsics.areEqual(arrayList3.get(this$0.i).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                            List<String> list8 = this$0.surveyAnswers;
                            int i13 = this$0.i;
                            fragmentTeacherSurveyQuestionsBinding = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding != null) {
                                text = null;
                            } else {
                                text = null;
                            }
                            list8.set(i13, String.valueOf(text));
                        }
                    }
                }
            }
            System.out.println(this$0.surveyAnswers);
            if (this$0.i == 0) {
                ArrayList<SurveyQuestion> arrayList31 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList31);
                if (arrayList31.size() - 2 == 1) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding15 = this$0.get_binding();
                    MaterialButton materialButton8 = fragmentTeacherSurveyQuestionsBinding15 != null ? fragmentTeacherSurveyQuestionsBinding15.backBtn : null;
                    if (materialButton8 != null) {
                        materialButton8.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding16 = this$0.get_binding();
                    MaterialButton materialButton9 = fragmentTeacherSurveyQuestionsBinding16 != null ? fragmentTeacherSurveyQuestionsBinding16.nextBtn : null;
                    if (materialButton9 != null) {
                        materialButton9.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding17 = this$0.get_binding();
                    TextView textView2 = fragmentTeacherSurveyQuestionsBinding17 != null ? fragmentTeacherSurveyQuestionsBinding17.questionTv : null;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding18 = this$0.get_binding();
                    MaterialButton materialButton10 = fragmentTeacherSurveyQuestionsBinding18 != null ? fragmentTeacherSurveyQuestionsBinding18.finishBtn : null;
                    if (materialButton10 != null) {
                        materialButton10.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding19 = this$0.get_binding();
                    LinearLayout linearLayout2 = fragmentTeacherSurveyQuestionsBinding19 != null ? fragmentTeacherSurveyQuestionsBinding19.finalQuestionsLyt : null;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(0);
                    }
                    ArrayList<SurveyQuestion> arrayList32 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList32);
                    if (Intrinsics.areEqual(arrayList32.get(0).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE) && !Intrinsics.areEqual(this$0.surveyAnswers.get(0), "")) {
                        HashMap<String, String> map10 = this$0.submitAnswer;
                        ArrayList<SurveyQuestion> arrayList33 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList33);
                        String str13 = "Option[" + arrayList33.get(0).getQid() + "]";
                        ArrayList<SurveyQuestion> arrayList34 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList34);
                        ArrayList<String> id7 = arrayList34.get(0).getId();
                        Intrinsics.checkNotNull(id7);
                        String str14 = id7.get(Integer.parseInt(this$0.surveyAnswers.get(0)));
                        Intrinsics.checkNotNullExpressionValue(str14, "surveyResponse!![0].id!![surveyAnswers[0].toInt()]");
                        map10.put(str13, str14);
                    } else {
                        ArrayList<SurveyQuestion> arrayList35 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList35);
                        if (Intrinsics.areEqual(arrayList35.get(0).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                            HashMap<String, String> map11 = this$0.submitAnswer;
                            ArrayList<SurveyQuestion> arrayList36 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList36);
                            map11.put("Option[" + arrayList36.get(0).getQid() + "]", this$0.surveyAnswers.get(0));
                            System.out.println((Object) this$0.surveyAnswers.get(0));
                        } else if (Intrinsics.areEqual(this$0.surveyAnswers.get(0), "")) {
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding20 = this$0.get_binding();
                            if (fragmentTeacherSurveyQuestionsBinding20 != null && (materialButton = fragmentTeacherSurveyQuestionsBinding20.finishBtn) != null) {
                                ToastExtKt.showSuccessToast(materialButton, "You have to complete all Mandatory questions to complete the survey.");
                            }
                        } else {
                            HashMap<String, String> map12 = this$0.submitAnswer;
                            ArrayList<SurveyQuestion> arrayList37 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList37);
                            String str15 = "Option[" + arrayList37.get(0).getQid() + "]";
                            ArrayList<SurveyQuestion> arrayList38 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList38);
                            ArrayList<String> id8 = arrayList38.get(0).getId();
                            Intrinsics.checkNotNull(id8);
                            String str16 = id8.get(Integer.parseInt(this$0.surveyAnswers.get(0)));
                            Intrinsics.checkNotNullExpressionValue(str16, "surveyResponse!![0].id!![surveyAnswers[0].toInt()]");
                            map12.put(str15, str16);
                        }
                    }
                } else {
                    size = this$0.surveyAnswers.size();
                    for (i2 = 0; i2 < size; i2++) {
                        System.out.println(i2);
                        arrayList5 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList5);
                        if (Intrinsics.areEqual(arrayList5.get(i2).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                            if (!Intrinsics.areEqual(this$0.surveyAnswers.get(i2), "")) {
                                HashMap<String, String> map13 = this$0.submitAnswer;
                                ArrayList<SurveyQuestion> arrayList39 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList39);
                                String str17 = "Option[" + arrayList39.get(i2).getQid() + "]";
                                ArrayList<SurveyQuestion> arrayList40 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList40);
                                ArrayList<String> id9 = arrayList40.get(i2).getId();
                                Intrinsics.checkNotNull(id9);
                                String str18 = id9.get(Integer.parseInt(this$0.surveyAnswers.get(i2)));
                                Intrinsics.checkNotNullExpressionValue(str18, "surveyResponse!![i].id!![surveyAnswers[i].toInt()]");
                                map13.put(str17, str18);
                                ArrayList<SurveyQuestion> arrayList41 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList41);
                                ArrayList<String> id10 = arrayList41.get(i2).getId();
                                Intrinsics.checkNotNull(id10);
                                System.out.println((Object) id10.get(Integer.parseInt(this$0.surveyAnswers.get(i2))));
                            }
                        } else {
                            arrayList6 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList6);
                            if (Intrinsics.areEqual(arrayList6.get(i2).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                                HashMap<String, String> map14 = this$0.submitAnswer;
                                ArrayList<SurveyQuestion> arrayList42 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList42);
                                map14.put("Option[" + arrayList42.get(i2).getQid() + "]", this$0.surveyAnswers.get(i2));
                                System.out.println((Object) this$0.surveyAnswers.get(i2));
                            } else {
                                HashMap<String, String> map15 = this$0.submitAnswer;
                                ArrayList<SurveyQuestion> arrayList43 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList43);
                                String str19 = "Option[" + arrayList43.get(i2).getQid() + "]";
                                ArrayList<SurveyQuestion> arrayList44 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList44);
                                ArrayList<String> id11 = arrayList44.get(i2).getId();
                                Intrinsics.checkNotNull(id11);
                                String str20 = id11.get(Integer.parseInt(this$0.surveyAnswers.get(i2)));
                                Intrinsics.checkNotNullExpressionValue(str20, "surveyResponse!![i].id!![surveyAnswers[i].toInt()]");
                                map15.put(str19, str20);
                            }
                        }
                    }
                }
            } else {
                size = this$0.surveyAnswers.size();
                while (i2 < size) {
                    System.out.println(i2);
                    arrayList5 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList5);
                    if (Intrinsics.areEqual(arrayList5.get(i2).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                        if (!Intrinsics.areEqual(this$0.surveyAnswers.get(i2), "")) {
                            HashMap<String, String> map16 = this$0.submitAnswer;
                            ArrayList<SurveyQuestion> arrayList310 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList310);
                            String str110 = "Option[" + arrayList310.get(i2).getQid() + "]";
                            ArrayList<SurveyQuestion> arrayList45 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList45);
                            ArrayList<String> id12 = arrayList45.get(i2).getId();
                            Intrinsics.checkNotNull(id12);
                            String str111 = id12.get(Integer.parseInt(this$0.surveyAnswers.get(i2)));
                            Intrinsics.checkNotNullExpressionValue(str111, "surveyResponse!![i].id!![surveyAnswers[i].toInt()]");
                            map16.put(str110, str111);
                            ArrayList<SurveyQuestion> arrayList46 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList46);
                            ArrayList<String> id13 = arrayList46.get(i2).getId();
                            Intrinsics.checkNotNull(id13);
                            System.out.println((Object) id13.get(Integer.parseInt(this$0.surveyAnswers.get(i2))));
                        }
                    } else {
                        arrayList6 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList6);
                        if (Intrinsics.areEqual(arrayList6.get(i2).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                            HashMap<String, String> map17 = this$0.submitAnswer;
                            ArrayList<SurveyQuestion> arrayList47 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList47);
                            map17.put("Option[" + arrayList47.get(i2).getQid() + "]", this$0.surveyAnswers.get(i2));
                            System.out.println((Object) this$0.surveyAnswers.get(i2));
                        } else {
                            HashMap<String, String> map18 = this$0.submitAnswer;
                            ArrayList<SurveyQuestion> arrayList48 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList48);
                            String str112 = "Option[" + arrayList48.get(i2).getQid() + "]";
                            ArrayList<SurveyQuestion> arrayList49 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList49);
                            ArrayList<String> id14 = arrayList49.get(i2).getId();
                            Intrinsics.checkNotNull(id14);
                            String str21 = id14.get(Integer.parseInt(this$0.surveyAnswers.get(i2)));
                            Intrinsics.checkNotNullExpressionValue(str21, "surveyResponse!![i].id!![surveyAnswers[i].toInt()]");
                            map18.put(str112, str21);
                        }
                    }
                }
            }
        }
        if (Intrinsics.areEqual(this$0.teacherId, "")) {
            int size3 = this$0.mandatoryQuestions.size();
            while (i5 < size3) {
                if (Intrinsics.areEqual(this$0.mandatoryQuestions.get(i5), "true") && Intrinsics.areEqual(this$0.surveyAnswers.get(i5), "")) {
                    this$0.mandatoryFlag = true;
                }
                i5++;
            }
            if (this$0.mandatoryFlag) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding21 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding21 == null || (materialButton3 = fragmentTeacherSurveyQuestionsBinding21.finishBtn) == null) {
                    return;
                }
                ToastExtKt.showErrorToast(materialButton3, "You have not attended all mandatory question.");
                return;
            }
            TeacherSurveyQuestionViewModel teacherSurveyQuestionViewModel = this$0.getTeacherSurveyQuestionViewModel();
            String str22 = this$0.id;
            Intrinsics.checkNotNull(str22);
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding22 = this$0.get_binding();
            String strValueOf = String.valueOf((fragmentTeacherSurveyQuestionsBinding22 == null || (textInputEditText4 = fragmentTeacherSurveyQuestionsBinding22.etRemarks) == null) ? null : textInputEditText4.getText());
            HashMap<String, String> map19 = this$0.submitAnswer;
            teacherSurveyQuestionViewModel.getSurveyAnswerSubmit(str22, strValueOf, map19, map19);
            return;
        }
        System.out.println((Object) "lol");
        System.out.println(this$0.submitAnswer);
        System.out.println((Object) "lol");
        int size4 = this$0.mandatoryQuestions.size();
        while (i5 < size4) {
            if (Intrinsics.areEqual(this$0.mandatoryQuestions.get(i5), "true") && Intrinsics.areEqual(this$0.surveyAnswers.get(i5), "")) {
                this$0.mandatoryFlag = true;
            }
            i5++;
        }
        if (this$0.mandatoryFlag) {
            System.out.println(this$0.mandatoryQuestions);
            System.out.println(this$0.surveyAnswers);
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding23 = this$0.get_binding();
            if (fragmentTeacherSurveyQuestionsBinding23 == null || (materialButton2 = fragmentTeacherSurveyQuestionsBinding23.finishBtn) == null) {
                return;
            }
            ToastExtKt.showErrorToast(materialButton2, "You have not attended all mandatory question.");
            return;
        }
        System.out.println(this$0.mandatoryQuestions);
        System.out.println(this$0.surveyAnswers);
        TeacherSurveyQuestionViewModel teacherSurveyQuestionViewModel2 = this$0.getTeacherSurveyQuestionViewModel();
        String str23 = this$0.id;
        Intrinsics.checkNotNull(str23);
        String str24 = this$0.teacherId;
        Intrinsics.checkNotNull(str24);
        String str25 = this$0.subjectId;
        Intrinsics.checkNotNull(str25);
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding24 = this$0.get_binding();
        String strValueOf2 = String.valueOf((fragmentTeacherSurveyQuestionsBinding24 == null || (textInputEditText3 = fragmentTeacherSurveyQuestionsBinding24.etStrength) == null) ? null : textInputEditText3.getText());
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding25 = this$0.get_binding();
        teacherSurveyQuestionViewModel2.getSurveyAnswerSubmit(str23, str24, str25, strValueOf2, String.valueOf((fragmentTeacherSurveyQuestionsBinding25 == null || (textInputEditText2 = fragmentTeacherSurveyQuestionsBinding25.etRemarks) == null) ? null : textInputEditText2.getText()), this$0.submitAnswer);
    }

    private final void listenResponse() {
        getTeacherSurveyQuestionViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseSurveyQuestionFragment.listenResponse$lambda$6(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$6(CourseSurveyQuestionFragment this$0, Resource resource) {
        MaterialButton materialButton;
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
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding = this$0.get_binding();
            if (fragmentTeacherSurveyQuestionsBinding == null || (materialButton = fragmentTeacherSurveyQuestionsBinding.finishBtn) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(materialButton, message);
            Unit unit = Unit.INSTANCE;
            return;
        }
        this$0.hideProgress();
        ArrayList<SurveyQuestion> arrayList = (ArrayList) resource.getData();
        if (arrayList != null) {
            this$0.showBaseView();
            this$0.surveyResponse = arrayList;
            System.out.println(arrayList);
            if (!Intrinsics.areEqual(this$0.teacherId, "")) {
                int size = arrayList.size() - 2;
                for (int i2 = 0; i2 < size; i2++) {
                    this$0.surveyAnswers.add(i2, "");
                    if (Intrinsics.areEqual(arrayList.get(i2).getRequired(), "true")) {
                        this$0.mandatoryQuestions.add(i2, "true");
                    } else {
                        this$0.mandatoryQuestions.add(i2, "false");
                    }
                    this$0.attendedOrNot.add(i2, "NOT");
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding2 = this$0.get_binding();
                TextView textView = fragmentTeacherSurveyQuestionsBinding2 != null ? fragmentTeacherSurveyQuestionsBinding2.questionTv : null;
                if (textView != null) {
                    int i3 = this$0.i + 1;
                    ArrayList<SurveyQuestion> arrayList2 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList2);
                    textView.setText(i3 + RemoteSettings.FORWARD_SLASH_STRING + (arrayList2.size() - 2));
                }
            } else {
                int size2 = arrayList.size() - 1;
                for (int i4 = 0; i4 < size2; i4++) {
                    this$0.surveyAnswers.add(i4, "");
                    if (Intrinsics.areEqual(arrayList.get(i4).getRequired(), "true")) {
                        this$0.mandatoryQuestions.add(i4, "true");
                    } else {
                        this$0.mandatoryQuestions.add(i4, "false");
                    }
                    this$0.attendedOrNot.add(i4, "NOT");
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding3 = this$0.get_binding();
                TextView textView2 = fragmentTeacherSurveyQuestionsBinding3 != null ? fragmentTeacherSurveyQuestionsBinding3.questionTv : null;
                if (textView2 != null) {
                    int i5 = this$0.i + 1;
                    ArrayList<SurveyQuestion> arrayList3 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList3);
                    textView2.setText(i5 + RemoteSettings.FORWARD_SLASH_STRING + (arrayList3.size() - 1));
                }
            }
            this$0.getAdapter().addItems(this$0.surveyAnswers, 0, this$0.mandatoryQuestions, this$0.attendedOrNot, 0);
            ArrayList<SurveyQuestion> arrayList4 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList4);
            String required = arrayList4.get(this$0.i).getRequired();
            Intrinsics.checkNotNull(required);
            if (Intrinsics.areEqual(required, "true")) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding4 = this$0.get_binding();
                TextView textView3 = fragmentTeacherSurveyQuestionsBinding4 != null ? fragmentTeacherSurveyQuestionsBinding4.requiredTv : null;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
            } else {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding5 = this$0.get_binding();
                TextView textView4 = fragmentTeacherSurveyQuestionsBinding5 != null ? fragmentTeacherSurveyQuestionsBinding5.requiredTv : null;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding6 = this$0.get_binding();
            TextView textView5 = fragmentTeacherSurveyQuestionsBinding6 != null ? fragmentTeacherSurveyQuestionsBinding6.teacherSurveyQuestion : null;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding7 = this$0.get_binding();
            TextView textView6 = fragmentTeacherSurveyQuestionsBinding7 != null ? fragmentTeacherSurveyQuestionsBinding7.teacherSurveyQuestion : null;
            if (textView6 != null) {
                ArrayList<SurveyQuestion> arrayList5 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList5);
                String question = arrayList5.get(this$0.i).getQuestion();
                Intrinsics.checkNotNull(question);
                textView6.setText("Q ) " + this$0.convertHtmlToString(question));
            }
            ArrayList<SurveyQuestion> arrayList6 = this$0.surveyResponse;
            Intrinsics.checkNotNull(arrayList6);
            if (Intrinsics.areEqual(arrayList6.get(this$0.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding8 = this$0.get_binding();
                TextView textView7 = fragmentTeacherSurveyQuestionsBinding8 != null ? fragmentTeacherSurveyQuestionsBinding8.teacherSurveyQuestionNo : null;
                if (textView7 != null) {
                    textView7.setText("Question " + (this$0.i + 1) + " (Multiple Choice Question)");
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding9 = this$0.get_binding();
                LinearLayout linearLayout = fragmentTeacherSurveyQuestionsBinding9 != null ? fragmentTeacherSurveyQuestionsBinding9.descriptiveAnswerLyt : null;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding10 = this$0.get_binding();
                LinearLayout linearLayout2 = fragmentTeacherSurveyQuestionsBinding10 != null ? fragmentTeacherSurveyQuestionsBinding10.multipleAnswerLyt : null;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                ArrayList<SurveyQuestion> arrayList7 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList7);
                ArrayList<String> option = arrayList7.get(this$0.i).getOption();
                Intrinsics.checkNotNull(option);
                if (option.size() == 2) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding11 = this$0.get_binding();
                    RadioButton radioButton = fragmentTeacherSurveyQuestionsBinding11 != null ? fragmentTeacherSurveyQuestionsBinding11.option1 : null;
                    if (radioButton != null) {
                        radioButton.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding12 = this$0.get_binding();
                    RadioButton radioButton2 = fragmentTeacherSurveyQuestionsBinding12 != null ? fragmentTeacherSurveyQuestionsBinding12.option2 : null;
                    if (radioButton2 != null) {
                        radioButton2.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding13 = this$0.get_binding();
                    RadioButton radioButton3 = fragmentTeacherSurveyQuestionsBinding13 != null ? fragmentTeacherSurveyQuestionsBinding13.option3 : null;
                    if (radioButton3 != null) {
                        radioButton3.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding14 = this$0.get_binding();
                    RadioButton radioButton4 = fragmentTeacherSurveyQuestionsBinding14 != null ? fragmentTeacherSurveyQuestionsBinding14.option4 : null;
                    if (radioButton4 != null) {
                        radioButton4.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding15 = this$0.get_binding();
                    RadioButton radioButton5 = fragmentTeacherSurveyQuestionsBinding15 != null ? fragmentTeacherSurveyQuestionsBinding15.option5 : null;
                    if (radioButton5 != null) {
                        radioButton5.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding16 = this$0.get_binding();
                    RadioButton radioButton6 = fragmentTeacherSurveyQuestionsBinding16 != null ? fragmentTeacherSurveyQuestionsBinding16.option6 : null;
                    if (radioButton6 != null) {
                        radioButton6.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding17 = this$0.get_binding();
                    RadioButton radioButton7 = fragmentTeacherSurveyQuestionsBinding17 != null ? fragmentTeacherSurveyQuestionsBinding17.option1 : null;
                    if (radioButton7 != null) {
                        ArrayList<SurveyQuestion> arrayList8 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList8);
                        ArrayList<String> option2 = arrayList8.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option2);
                        String str = option2.get(0);
                        Intrinsics.checkNotNullExpressionValue(str, "surveyResponse!![i].option!![0]");
                        radioButton7.setText(this$0.convertHtmlToString(str));
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding18 = this$0.get_binding();
                    RadioButton radioButton8 = fragmentTeacherSurveyQuestionsBinding18 != null ? fragmentTeacherSurveyQuestionsBinding18.option2 : null;
                    if (radioButton8 != null) {
                        ArrayList<SurveyQuestion> arrayList9 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList9);
                        ArrayList<String> option3 = arrayList9.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option3);
                        String str2 = option3.get(1);
                        Intrinsics.checkNotNullExpressionValue(str2, "surveyResponse!![i].option!![1]");
                        radioButton8.setText(this$0.convertHtmlToString(str2));
                    }
                } else {
                    ArrayList<SurveyQuestion> arrayList10 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList10);
                    ArrayList<String> option4 = arrayList10.get(this$0.i).getOption();
                    Intrinsics.checkNotNull(option4);
                    if (option4.size() == 3) {
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding19 = this$0.get_binding();
                        RadioButton radioButton9 = fragmentTeacherSurveyQuestionsBinding19 != null ? fragmentTeacherSurveyQuestionsBinding19.option1 : null;
                        if (radioButton9 != null) {
                            radioButton9.setVisibility(0);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding20 = this$0.get_binding();
                        RadioButton radioButton10 = fragmentTeacherSurveyQuestionsBinding20 != null ? fragmentTeacherSurveyQuestionsBinding20.option2 : null;
                        if (radioButton10 != null) {
                            radioButton10.setVisibility(0);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding21 = this$0.get_binding();
                        RadioButton radioButton11 = fragmentTeacherSurveyQuestionsBinding21 != null ? fragmentTeacherSurveyQuestionsBinding21.option3 : null;
                        if (radioButton11 != null) {
                            radioButton11.setVisibility(0);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding22 = this$0.get_binding();
                        RadioButton radioButton12 = fragmentTeacherSurveyQuestionsBinding22 != null ? fragmentTeacherSurveyQuestionsBinding22.option4 : null;
                        if (radioButton12 != null) {
                            radioButton12.setVisibility(8);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding23 = this$0.get_binding();
                        RadioButton radioButton13 = fragmentTeacherSurveyQuestionsBinding23 != null ? fragmentTeacherSurveyQuestionsBinding23.option5 : null;
                        if (radioButton13 != null) {
                            radioButton13.setVisibility(8);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding24 = this$0.get_binding();
                        RadioButton radioButton14 = fragmentTeacherSurveyQuestionsBinding24 != null ? fragmentTeacherSurveyQuestionsBinding24.option6 : null;
                        if (radioButton14 != null) {
                            radioButton14.setVisibility(8);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding25 = this$0.get_binding();
                        RadioButton radioButton15 = fragmentTeacherSurveyQuestionsBinding25 != null ? fragmentTeacherSurveyQuestionsBinding25.option1 : null;
                        if (radioButton15 != null) {
                            ArrayList<SurveyQuestion> arrayList11 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList11);
                            ArrayList<String> option5 = arrayList11.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option5);
                            String str3 = option5.get(0);
                            Intrinsics.checkNotNullExpressionValue(str3, "surveyResponse!![i].option!![0]");
                            radioButton15.setText(this$0.convertHtmlToString(str3));
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding26 = this$0.get_binding();
                        RadioButton radioButton16 = fragmentTeacherSurveyQuestionsBinding26 != null ? fragmentTeacherSurveyQuestionsBinding26.option2 : null;
                        if (radioButton16 != null) {
                            ArrayList<SurveyQuestion> arrayList12 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList12);
                            ArrayList<String> option6 = arrayList12.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option6);
                            String str4 = option6.get(1);
                            Intrinsics.checkNotNullExpressionValue(str4, "surveyResponse!![i].option!![1]");
                            radioButton16.setText(this$0.convertHtmlToString(str4));
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding27 = this$0.get_binding();
                        RadioButton radioButton17 = fragmentTeacherSurveyQuestionsBinding27 != null ? fragmentTeacherSurveyQuestionsBinding27.option3 : null;
                        if (radioButton17 != null) {
                            ArrayList<SurveyQuestion> arrayList13 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList13);
                            ArrayList<String> option7 = arrayList13.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option7);
                            String str5 = option7.get(2);
                            Intrinsics.checkNotNullExpressionValue(str5, "surveyResponse!![i].option!![2]");
                            radioButton17.setText(this$0.convertHtmlToString(str5));
                        }
                    } else {
                        ArrayList<SurveyQuestion> arrayList14 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList14);
                        ArrayList<String> option8 = arrayList14.get(this$0.i).getOption();
                        Intrinsics.checkNotNull(option8);
                        if (option8.size() == 4) {
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding28 = this$0.get_binding();
                            RadioButton radioButton18 = fragmentTeacherSurveyQuestionsBinding28 != null ? fragmentTeacherSurveyQuestionsBinding28.option1 : null;
                            if (radioButton18 != null) {
                                radioButton18.setVisibility(0);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding29 = this$0.get_binding();
                            RadioButton radioButton19 = fragmentTeacherSurveyQuestionsBinding29 != null ? fragmentTeacherSurveyQuestionsBinding29.option2 : null;
                            if (radioButton19 != null) {
                                radioButton19.setVisibility(0);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding30 = this$0.get_binding();
                            RadioButton radioButton20 = fragmentTeacherSurveyQuestionsBinding30 != null ? fragmentTeacherSurveyQuestionsBinding30.option3 : null;
                            if (radioButton20 != null) {
                                radioButton20.setVisibility(0);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding31 = this$0.get_binding();
                            RadioButton radioButton21 = fragmentTeacherSurveyQuestionsBinding31 != null ? fragmentTeacherSurveyQuestionsBinding31.option4 : null;
                            if (radioButton21 != null) {
                                radioButton21.setVisibility(0);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding32 = this$0.get_binding();
                            RadioButton radioButton22 = fragmentTeacherSurveyQuestionsBinding32 != null ? fragmentTeacherSurveyQuestionsBinding32.option5 : null;
                            if (radioButton22 != null) {
                                radioButton22.setVisibility(8);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding33 = this$0.get_binding();
                            RadioButton radioButton23 = fragmentTeacherSurveyQuestionsBinding33 != null ? fragmentTeacherSurveyQuestionsBinding33.option6 : null;
                            if (radioButton23 != null) {
                                radioButton23.setVisibility(8);
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding34 = this$0.get_binding();
                            RadioButton radioButton24 = fragmentTeacherSurveyQuestionsBinding34 != null ? fragmentTeacherSurveyQuestionsBinding34.option1 : null;
                            if (radioButton24 != null) {
                                ArrayList<SurveyQuestion> arrayList15 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList15);
                                ArrayList<String> option9 = arrayList15.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option9);
                                String str6 = option9.get(0);
                                Intrinsics.checkNotNullExpressionValue(str6, "surveyResponse!![i].option!![0]");
                                radioButton24.setText(this$0.convertHtmlToString(str6));
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding35 = this$0.get_binding();
                            RadioButton radioButton25 = fragmentTeacherSurveyQuestionsBinding35 != null ? fragmentTeacherSurveyQuestionsBinding35.option2 : null;
                            if (radioButton25 != null) {
                                ArrayList<SurveyQuestion> arrayList16 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList16);
                                ArrayList<String> option10 = arrayList16.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option10);
                                String str7 = option10.get(1);
                                Intrinsics.checkNotNullExpressionValue(str7, "surveyResponse!![i].option!![1]");
                                radioButton25.setText(this$0.convertHtmlToString(str7));
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding36 = this$0.get_binding();
                            RadioButton radioButton26 = fragmentTeacherSurveyQuestionsBinding36 != null ? fragmentTeacherSurveyQuestionsBinding36.option3 : null;
                            if (radioButton26 != null) {
                                ArrayList<SurveyQuestion> arrayList17 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList17);
                                ArrayList<String> option11 = arrayList17.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option11);
                                String str8 = option11.get(2);
                                Intrinsics.checkNotNullExpressionValue(str8, "surveyResponse!![i].option!![2]");
                                radioButton26.setText(this$0.convertHtmlToString(str8));
                            }
                            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding37 = this$0.get_binding();
                            RadioButton radioButton27 = fragmentTeacherSurveyQuestionsBinding37 != null ? fragmentTeacherSurveyQuestionsBinding37.option4 : null;
                            if (radioButton27 != null) {
                                ArrayList<SurveyQuestion> arrayList18 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList18);
                                ArrayList<String> option12 = arrayList18.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option12);
                                String str9 = option12.get(3);
                                Intrinsics.checkNotNullExpressionValue(str9, "surveyResponse!![i].option!![3]");
                                radioButton27.setText(this$0.convertHtmlToString(str9));
                            }
                        } else {
                            ArrayList<SurveyQuestion> arrayList19 = this$0.surveyResponse;
                            Intrinsics.checkNotNull(arrayList19);
                            ArrayList<String> option13 = arrayList19.get(this$0.i).getOption();
                            Intrinsics.checkNotNull(option13);
                            if (option13.size() == 5) {
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding38 = this$0.get_binding();
                                RadioButton radioButton28 = fragmentTeacherSurveyQuestionsBinding38 != null ? fragmentTeacherSurveyQuestionsBinding38.option1 : null;
                                if (radioButton28 != null) {
                                    radioButton28.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding39 = this$0.get_binding();
                                RadioButton radioButton29 = fragmentTeacherSurveyQuestionsBinding39 != null ? fragmentTeacherSurveyQuestionsBinding39.option2 : null;
                                if (radioButton29 != null) {
                                    radioButton29.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding40 = this$0.get_binding();
                                RadioButton radioButton30 = fragmentTeacherSurveyQuestionsBinding40 != null ? fragmentTeacherSurveyQuestionsBinding40.option3 : null;
                                if (radioButton30 != null) {
                                    radioButton30.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding41 = this$0.get_binding();
                                RadioButton radioButton31 = fragmentTeacherSurveyQuestionsBinding41 != null ? fragmentTeacherSurveyQuestionsBinding41.option4 : null;
                                if (radioButton31 != null) {
                                    radioButton31.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding42 = this$0.get_binding();
                                RadioButton radioButton32 = fragmentTeacherSurveyQuestionsBinding42 != null ? fragmentTeacherSurveyQuestionsBinding42.option5 : null;
                                if (radioButton32 != null) {
                                    radioButton32.setVisibility(0);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding43 = this$0.get_binding();
                                RadioButton radioButton33 = fragmentTeacherSurveyQuestionsBinding43 != null ? fragmentTeacherSurveyQuestionsBinding43.option6 : null;
                                if (radioButton33 != null) {
                                    radioButton33.setVisibility(8);
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding44 = this$0.get_binding();
                                RadioButton radioButton34 = fragmentTeacherSurveyQuestionsBinding44 != null ? fragmentTeacherSurveyQuestionsBinding44.option1 : null;
                                if (radioButton34 != null) {
                                    ArrayList<SurveyQuestion> arrayList20 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList20);
                                    ArrayList<String> option14 = arrayList20.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option14);
                                    String str10 = option14.get(0);
                                    Intrinsics.checkNotNullExpressionValue(str10, "surveyResponse!![i].option!![0]");
                                    radioButton34.setText(this$0.convertHtmlToString(str10));
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding45 = this$0.get_binding();
                                RadioButton radioButton35 = fragmentTeacherSurveyQuestionsBinding45 != null ? fragmentTeacherSurveyQuestionsBinding45.option2 : null;
                                if (radioButton35 != null) {
                                    ArrayList<SurveyQuestion> arrayList21 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList21);
                                    ArrayList<String> option15 = arrayList21.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option15);
                                    String str11 = option15.get(1);
                                    Intrinsics.checkNotNullExpressionValue(str11, "surveyResponse!![i].option!![1]");
                                    radioButton35.setText(this$0.convertHtmlToString(str11));
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding46 = this$0.get_binding();
                                RadioButton radioButton36 = fragmentTeacherSurveyQuestionsBinding46 != null ? fragmentTeacherSurveyQuestionsBinding46.option3 : null;
                                if (radioButton36 != null) {
                                    ArrayList<SurveyQuestion> arrayList22 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList22);
                                    ArrayList<String> option16 = arrayList22.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option16);
                                    String str12 = option16.get(2);
                                    Intrinsics.checkNotNullExpressionValue(str12, "surveyResponse!![i].option!![2]");
                                    radioButton36.setText(this$0.convertHtmlToString(str12));
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding47 = this$0.get_binding();
                                RadioButton radioButton37 = fragmentTeacherSurveyQuestionsBinding47 != null ? fragmentTeacherSurveyQuestionsBinding47.option4 : null;
                                if (radioButton37 != null) {
                                    ArrayList<SurveyQuestion> arrayList23 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList23);
                                    ArrayList<String> option17 = arrayList23.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option17);
                                    String str13 = option17.get(3);
                                    Intrinsics.checkNotNullExpressionValue(str13, "surveyResponse!![i].option!![3]");
                                    radioButton37.setText(this$0.convertHtmlToString(str13));
                                }
                                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding48 = this$0.get_binding();
                                RadioButton radioButton38 = fragmentTeacherSurveyQuestionsBinding48 != null ? fragmentTeacherSurveyQuestionsBinding48.option5 : null;
                                if (radioButton38 != null) {
                                    ArrayList<SurveyQuestion> arrayList24 = this$0.surveyResponse;
                                    Intrinsics.checkNotNull(arrayList24);
                                    ArrayList<String> option18 = arrayList24.get(this$0.i).getOption();
                                    Intrinsics.checkNotNull(option18);
                                    String str14 = option18.get(4);
                                    Intrinsics.checkNotNullExpressionValue(str14, "surveyResponse!![i].option!![4]");
                                    radioButton38.setText(this$0.convertHtmlToString(str14));
                                }
                            } else {
                                ArrayList<SurveyQuestion> arrayList25 = this$0.surveyResponse;
                                Intrinsics.checkNotNull(arrayList25);
                                ArrayList<String> option19 = arrayList25.get(this$0.i).getOption();
                                Intrinsics.checkNotNull(option19);
                                if (option19.size() == 6) {
                                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding49 = this$0.get_binding();
                                    RadioButton radioButton39 = fragmentTeacherSurveyQuestionsBinding49 != null ? fragmentTeacherSurveyQuestionsBinding49.option1 : null;
                                    if (radioButton39 != null) {
                                        radioButton39.setVisibility(0);
                                    }
                                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding50 = this$0.get_binding();
                                    RadioButton radioButton40 = fragmentTeacherSurveyQuestionsBinding50 != null ? fragmentTeacherSurveyQuestionsBinding50.option2 : null;
                                    if (radioButton40 != null) {
                                        radioButton40.setVisibility(0);
                                    }
                                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding51 = this$0.get_binding();
                                    RadioButton radioButton41 = fragmentTeacherSurveyQuestionsBinding51 != null ? fragmentTeacherSurveyQuestionsBinding51.option3 : null;
                                    if (radioButton41 != null) {
                                        radioButton41.setVisibility(0);
                                    }
                                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding52 = this$0.get_binding();
                                    RadioButton radioButton42 = fragmentTeacherSurveyQuestionsBinding52 != null ? fragmentTeacherSurveyQuestionsBinding52.option4 : null;
                                    if (radioButton42 != null) {
                                        radioButton42.setVisibility(0);
                                    }
                                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding53 = this$0.get_binding();
                                    RadioButton radioButton43 = fragmentTeacherSurveyQuestionsBinding53 != null ? fragmentTeacherSurveyQuestionsBinding53.option5 : null;
                                    if (radioButton43 != null) {
                                        radioButton43.setVisibility(0);
                                    }
                                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding54 = this$0.get_binding();
                                    RadioButton radioButton44 = fragmentTeacherSurveyQuestionsBinding54 != null ? fragmentTeacherSurveyQuestionsBinding54.option6 : null;
                                    if (radioButton44 != null) {
                                        radioButton44.setVisibility(0);
                                    }
                                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding55 = this$0.get_binding();
                                    RadioButton radioButton45 = fragmentTeacherSurveyQuestionsBinding55 != null ? fragmentTeacherSurveyQuestionsBinding55.option1 : null;
                                    if (radioButton45 != null) {
                                        ArrayList<SurveyQuestion> arrayList26 = this$0.surveyResponse;
                                        Intrinsics.checkNotNull(arrayList26);
                                        ArrayList<String> option20 = arrayList26.get(this$0.i).getOption();
                                        Intrinsics.checkNotNull(option20);
                                        String str15 = option20.get(0);
                                        Intrinsics.checkNotNullExpressionValue(str15, "surveyResponse!![i].option!![0]");
                                        radioButton45.setText(this$0.convertHtmlToString(str15));
                                    }
                                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding56 = this$0.get_binding();
                                    RadioButton radioButton46 = fragmentTeacherSurveyQuestionsBinding56 != null ? fragmentTeacherSurveyQuestionsBinding56.option2 : null;
                                    if (radioButton46 != null) {
                                        ArrayList<SurveyQuestion> arrayList27 = this$0.surveyResponse;
                                        Intrinsics.checkNotNull(arrayList27);
                                        ArrayList<String> option21 = arrayList27.get(this$0.i).getOption();
                                        Intrinsics.checkNotNull(option21);
                                        String str16 = option21.get(1);
                                        Intrinsics.checkNotNullExpressionValue(str16, "surveyResponse!![i].option!![1]");
                                        radioButton46.setText(this$0.convertHtmlToString(str16));
                                    }
                                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding57 = this$0.get_binding();
                                    RadioButton radioButton47 = fragmentTeacherSurveyQuestionsBinding57 != null ? fragmentTeacherSurveyQuestionsBinding57.option3 : null;
                                    if (radioButton47 != null) {
                                        ArrayList<SurveyQuestion> arrayList28 = this$0.surveyResponse;
                                        Intrinsics.checkNotNull(arrayList28);
                                        ArrayList<String> option22 = arrayList28.get(this$0.i).getOption();
                                        Intrinsics.checkNotNull(option22);
                                        String str17 = option22.get(2);
                                        Intrinsics.checkNotNullExpressionValue(str17, "surveyResponse!![i].option!![2]");
                                        radioButton47.setText(this$0.convertHtmlToString(str17));
                                    }
                                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding58 = this$0.get_binding();
                                    RadioButton radioButton48 = fragmentTeacherSurveyQuestionsBinding58 != null ? fragmentTeacherSurveyQuestionsBinding58.option4 : null;
                                    if (radioButton48 != null) {
                                        ArrayList<SurveyQuestion> arrayList29 = this$0.surveyResponse;
                                        Intrinsics.checkNotNull(arrayList29);
                                        ArrayList<String> option23 = arrayList29.get(this$0.i).getOption();
                                        Intrinsics.checkNotNull(option23);
                                        String str18 = option23.get(3);
                                        Intrinsics.checkNotNullExpressionValue(str18, "surveyResponse!![i].option!![3]");
                                        radioButton48.setText(this$0.convertHtmlToString(str18));
                                    }
                                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding59 = this$0.get_binding();
                                    RadioButton radioButton49 = fragmentTeacherSurveyQuestionsBinding59 != null ? fragmentTeacherSurveyQuestionsBinding59.option5 : null;
                                    if (radioButton49 != null) {
                                        ArrayList<SurveyQuestion> arrayList30 = this$0.surveyResponse;
                                        Intrinsics.checkNotNull(arrayList30);
                                        ArrayList<String> option24 = arrayList30.get(this$0.i).getOption();
                                        Intrinsics.checkNotNull(option24);
                                        String str19 = option24.get(4);
                                        Intrinsics.checkNotNullExpressionValue(str19, "surveyResponse!![i].option!![4]");
                                        radioButton49.setText(this$0.convertHtmlToString(str19));
                                    }
                                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding60 = this$0.get_binding();
                                    RadioButton radioButton50 = fragmentTeacherSurveyQuestionsBinding60 != null ? fragmentTeacherSurveyQuestionsBinding60.option6 : null;
                                    if (radioButton50 != null) {
                                        ArrayList<SurveyQuestion> arrayList31 = this$0.surveyResponse;
                                        Intrinsics.checkNotNull(arrayList31);
                                        ArrayList<String> option25 = arrayList31.get(this$0.i).getOption();
                                        Intrinsics.checkNotNull(option25);
                                        String str20 = option25.get(5);
                                        Intrinsics.checkNotNullExpressionValue(str20, "surveyResponse!![i].option!![5]");
                                        radioButton50.setText(this$0.convertHtmlToString(str20));
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                ArrayList<SurveyQuestion> arrayList32 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList32);
                if (Intrinsics.areEqual(arrayList32.get(this$0.i).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding61 = this$0.get_binding();
                    TextView textView8 = fragmentTeacherSurveyQuestionsBinding61 != null ? fragmentTeacherSurveyQuestionsBinding61.teacherSurveyQuestionNo : null;
                    if (textView8 != null) {
                        textView8.setText("Question " + (this$0.i + 1) + " (Descriptive)");
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding62 = this$0.get_binding();
                    LinearLayout linearLayout3 = fragmentTeacherSurveyQuestionsBinding62 != null ? fragmentTeacherSurveyQuestionsBinding62.descriptiveAnswerLyt : null;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding63 = this$0.get_binding();
                    LinearLayout linearLayout4 = fragmentTeacherSurveyQuestionsBinding63 != null ? fragmentTeacherSurveyQuestionsBinding63.multipleAnswerLyt : null;
                    if (linearLayout4 != null) {
                        linearLayout4.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding64 = this$0.get_binding();
                    TextView textView9 = fragmentTeacherSurveyQuestionsBinding64 != null ? fragmentTeacherSurveyQuestionsBinding64.teacherSurveyQuestion : null;
                    if (textView9 != null) {
                        ArrayList<SurveyQuestion> arrayList33 = this$0.surveyResponse;
                        Intrinsics.checkNotNull(arrayList33);
                        String question2 = arrayList33.get(this$0.i).getQuestion();
                        Intrinsics.checkNotNull(question2);
                        textView9.setText("Q ) " + this$0.convertHtmlToString(question2));
                    }
                }
            }
            if (!Intrinsics.areEqual(this$0.teacherId, "")) {
                if (this$0.i == 0) {
                    ArrayList<SurveyQuestion> arrayList34 = this$0.surveyResponse;
                    Intrinsics.checkNotNull(arrayList34);
                    if (arrayList34.size() - 2 == 1) {
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding65 = this$0.get_binding();
                        MaterialButton materialButton2 = fragmentTeacherSurveyQuestionsBinding65 != null ? fragmentTeacherSurveyQuestionsBinding65.backBtn : null;
                        if (materialButton2 != null) {
                            materialButton2.setVisibility(8);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding66 = this$0.get_binding();
                        MaterialButton materialButton3 = fragmentTeacherSurveyQuestionsBinding66 != null ? fragmentTeacherSurveyQuestionsBinding66.nextBtn : null;
                        if (materialButton3 != null) {
                            materialButton3.setVisibility(8);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding67 = this$0.get_binding();
                        TextView textView10 = fragmentTeacherSurveyQuestionsBinding67 != null ? fragmentTeacherSurveyQuestionsBinding67.questionTv : null;
                        if (textView10 != null) {
                            textView10.setVisibility(8);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding68 = this$0.get_binding();
                        MaterialButton materialButton4 = fragmentTeacherSurveyQuestionsBinding68 != null ? fragmentTeacherSurveyQuestionsBinding68.finishBtn : null;
                        if (materialButton4 != null) {
                            materialButton4.setVisibility(0);
                        }
                        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding69 = this$0.get_binding();
                        LinearLayout linearLayout5 = fragmentTeacherSurveyQuestionsBinding69 != null ? fragmentTeacherSurveyQuestionsBinding69.finalQuestionsLyt : null;
                        if (linearLayout5 != null) {
                            linearLayout5.setVisibility(0);
                        }
                    }
                }
            } else if (this$0.i == 0) {
                ArrayList<SurveyQuestion> arrayList35 = this$0.surveyResponse;
                Intrinsics.checkNotNull(arrayList35);
                if (arrayList35.size() - 1 == 1) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding70 = this$0.get_binding();
                    MaterialButton materialButton5 = fragmentTeacherSurveyQuestionsBinding70 != null ? fragmentTeacherSurveyQuestionsBinding70.backBtn : null;
                    if (materialButton5 != null) {
                        materialButton5.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding71 = this$0.get_binding();
                    MaterialButton materialButton6 = fragmentTeacherSurveyQuestionsBinding71 != null ? fragmentTeacherSurveyQuestionsBinding71.nextBtn : null;
                    if (materialButton6 != null) {
                        materialButton6.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding72 = this$0.get_binding();
                    TextView textView11 = fragmentTeacherSurveyQuestionsBinding72 != null ? fragmentTeacherSurveyQuestionsBinding72.questionTv : null;
                    if (textView11 != null) {
                        textView11.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding73 = this$0.get_binding();
                    MaterialButton materialButton7 = fragmentTeacherSurveyQuestionsBinding73 != null ? fragmentTeacherSurveyQuestionsBinding73.finishBtn : null;
                    if (materialButton7 != null) {
                        materialButton7.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding74 = this$0.get_binding();
                    LinearLayout linearLayout6 = fragmentTeacherSurveyQuestionsBinding74 != null ? fragmentTeacherSurveyQuestionsBinding74.finalQuestionsLyt : null;
                    if (linearLayout6 != null) {
                        linearLayout6.setVisibility(0);
                    }
                }
            }
            Unit unit2 = Unit.INSTANCE;
            Unit unit3 = Unit.INSTANCE;
        }
    }

    private final void listenAnswerResponse() {
        getTeacherSurveyQuestionViewModel().getSubmitResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseSurveyQuestionFragment.listenAnswerResponse$lambda$8(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenAnswerResponse$lambda$8(CourseSurveyQuestionFragment this$0, Resource resource) {
        MaterialButton finishBtn;
        MaterialButton finishBtn2;
        MaterialButton materialButton;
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
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding = this$0.get_binding();
            if (fragmentTeacherSurveyQuestionsBinding == null || (materialButton = fragmentTeacherSurveyQuestionsBinding.finishBtn) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(materialButton, message);
            return;
        }
        this$0.hideProgress();
        SubmitResponse submitResponse = (SubmitResponse) resource.getData();
        if (submitResponse != null) {
            this$0.showBaseView();
            if (Intrinsics.areEqual(submitResponse.getStatus(), "Success")) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding2 = this$0.get_binding();
                if (fragmentTeacherSurveyQuestionsBinding2 != null && (finishBtn2 = fragmentTeacherSurveyQuestionsBinding2.finishBtn) != null) {
                    Intrinsics.checkNotNullExpressionValue(finishBtn2, "finishBtn");
                    ToastExtKt.showSuccessToast(finishBtn2, submitResponse.getResponse());
                }
                MainCallBackListener mainCallBackListener = this$0.listener;
                if (mainCallBackListener != null) {
                    mainCallBackListener.onSurveyCompleted(this$0.surveyFlag, this$0.id);
                    return;
                }
                return;
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding3 = this$0.get_binding();
            if (fragmentTeacherSurveyQuestionsBinding3 == null || (finishBtn = fragmentTeacherSurveyQuestionsBinding3.finishBtn) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(finishBtn, "finishBtn");
            ToastExtKt.showErrorToast(finishBtn, submitResponse.getResponse());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    public final String convertHtmlToString(String html) {
        Intrinsics.checkNotNullParameter(html, "html");
        Spanned spannedFromHtml = Html.fromHtml(html, 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(html, Html.FROM_HTML_MODE_LEGACY)");
        return spannedFromHtml.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof MainCallBackListener) {
            this.listener = (MainCallBackListener) context;
        } else {
            super.onAttach(context);
        }
    }

    /* JADX WARN: Code duplicated, block: B:252:0x038b  */
    /* JADX WARN: Code duplicated, block: B:257:0x039c  */
    @Override // in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionAdapter.SurveyCallBack
    public void doTheSurvey(String qNo, int j) {
        TextInputEditText textInputEditText;
        TextInputEditText textInputEditText2;
        TextInputEditText textInputEditText3;
        TextInputEditText textInputEditText4;
        RadioGroup radioGroup;
        TextInputEditText textInputEditText5;
        TextInputEditText textInputEditText6;
        TextInputEditText textInputEditText7;
        TextInputEditText textInputEditText8;
        TextInputEditText textInputEditText9;
        TextInputEditText textInputEditText10;
        TextInputEditText textInputEditText11;
        TextInputEditText textInputEditText12;
        TextInputEditText textInputEditText13;
        TextInputEditText textInputEditText14;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding;
        Editable text;
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding2;
        TextInputEditText textInputEditText15;
        TextInputEditText textInputEditText16;
        TextInputEditText textInputEditText17;
        TextInputEditText textInputEditText18;
        RadioGroup radioGroup2;
        TextInputEditText textInputEditText19;
        TextInputEditText textInputEditText20;
        TextInputEditText textInputEditText21;
        TextInputEditText textInputEditText22;
        TextInputEditText textInputEditText23;
        TextInputEditText textInputEditText24;
        Intrinsics.checkNotNullParameter(qNo, "qNo");
        if (Intrinsics.areEqual(qNo, "0") && StringsKt.contains$default((CharSequence) getPreference().getBaseUrl(), (CharSequence) "mbits", false, 2, (Object) null)) {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding3 = get_binding();
            CardView cardView = fragmentTeacherSurveyQuestionsBinding3 != null ? fragmentTeacherSurveyQuestionsBinding3.mbitsLyt : null;
            if (cardView != null) {
                cardView.setVisibility(0);
            }
        } else {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding4 = get_binding();
            CardView cardView2 = fragmentTeacherSurveyQuestionsBinding4 != null ? fragmentTeacherSurveyQuestionsBinding4.mbitsLyt : null;
            if (cardView2 != null) {
                cardView2.setVisibility(8);
            }
        }
        if (!Intrinsics.areEqual(this.teacherId, "")) {
            int i = Integer.parseInt(qNo);
            this.i = i;
            this.attendedOrNot.set(i, "YES");
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding5 = get_binding();
            TextView textView = fragmentTeacherSurveyQuestionsBinding5 != null ? fragmentTeacherSurveyQuestionsBinding5.questionTv : null;
            if (textView != null) {
                int i2 = this.i + 1;
                ArrayList<SurveyQuestion> arrayList = this.surveyResponse;
                Intrinsics.checkNotNull(arrayList);
                textView.setText(i2 + RemoteSettings.FORWARD_SLASH_STRING + (arrayList.size() - 2));
            }
            int i3 = this.i;
            ArrayList<SurveyQuestion> arrayList2 = this.surveyResponse;
            Intrinsics.checkNotNull(arrayList2);
            if (i3 == arrayList2.size() - 4) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding6 = get_binding();
                System.out.println((Object) String.valueOf((fragmentTeacherSurveyQuestionsBinding6 == null || (textInputEditText24 = fragmentTeacherSurveyQuestionsBinding6.etDescriptive) == null) ? null : textInputEditText24.getText()));
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding7 = get_binding();
                this.strength = String.valueOf((fragmentTeacherSurveyQuestionsBinding7 == null || (textInputEditText23 = fragmentTeacherSurveyQuestionsBinding7.etStrength) == null) ? null : textInputEditText23.getText());
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding8 = get_binding();
                this.remarks = String.valueOf((fragmentTeacherSurveyQuestionsBinding8 == null || (textInputEditText22 = fragmentTeacherSurveyQuestionsBinding8.etRemarks) == null) ? null : textInputEditText22.getText());
                System.out.println((Object) "tech");
                System.out.println(this.i + 1);
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding9 = get_binding();
                String strValueOf = String.valueOf((fragmentTeacherSurveyQuestionsBinding9 == null || (textInputEditText21 = fragmentTeacherSurveyQuestionsBinding9.etDescriptive) == null) ? null : textInputEditText21.getText());
                this.lastDesc = strValueOf;
                System.out.println((Object) strValueOf);
                System.out.println((Object) "tech");
            }
            if (this.i == 0) {
                this.i = 0;
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding10 = get_binding();
                MaterialButton materialButton = fragmentTeacherSurveyQuestionsBinding10 != null ? fragmentTeacherSurveyQuestionsBinding10.backBtn : null;
                if (materialButton != null) {
                    materialButton.setVisibility(4);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding11 = get_binding();
                MaterialButton materialButton2 = fragmentTeacherSurveyQuestionsBinding11 != null ? fragmentTeacherSurveyQuestionsBinding11.nextBtn : null;
                if (materialButton2 != null) {
                    materialButton2.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding12 = get_binding();
                MaterialButton materialButton3 = fragmentTeacherSurveyQuestionsBinding12 != null ? fragmentTeacherSurveyQuestionsBinding12.finishBtn : null;
                if (materialButton3 != null) {
                    materialButton3.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding13 = get_binding();
                TextView textView2 = fragmentTeacherSurveyQuestionsBinding13 != null ? fragmentTeacherSurveyQuestionsBinding13.questionTv : null;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
            } else {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding14 = get_binding();
                MaterialButton materialButton4 = fragmentTeacherSurveyQuestionsBinding14 != null ? fragmentTeacherSurveyQuestionsBinding14.backBtn : null;
                if (materialButton4 != null) {
                    materialButton4.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding15 = get_binding();
                MaterialButton materialButton5 = fragmentTeacherSurveyQuestionsBinding15 != null ? fragmentTeacherSurveyQuestionsBinding15.nextBtn : null;
                if (materialButton5 != null) {
                    materialButton5.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding16 = get_binding();
                MaterialButton materialButton6 = fragmentTeacherSurveyQuestionsBinding16 != null ? fragmentTeacherSurveyQuestionsBinding16.finishBtn : null;
                if (materialButton6 != null) {
                    materialButton6.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding17 = get_binding();
                TextView textView3 = fragmentTeacherSurveyQuestionsBinding17 != null ? fragmentTeacherSurveyQuestionsBinding17.questionTv : null;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
            }
            int i4 = this.i;
            ArrayList<SurveyQuestion> arrayList3 = this.surveyResponse;
            Intrinsics.checkNotNull(arrayList3);
            if (i4 > arrayList3.size() - 3) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding18 = get_binding();
                MaterialButton materialButton7 = fragmentTeacherSurveyQuestionsBinding18 != null ? fragmentTeacherSurveyQuestionsBinding18.nextBtn : null;
                if (materialButton7 != null) {
                    materialButton7.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding19 = get_binding();
                MaterialButton materialButton8 = fragmentTeacherSurveyQuestionsBinding19 != null ? fragmentTeacherSurveyQuestionsBinding19.finishBtn : null;
                if (materialButton8 != null) {
                    materialButton8.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding20 = get_binding();
                TextView textView4 = fragmentTeacherSurveyQuestionsBinding20 != null ? fragmentTeacherSurveyQuestionsBinding20.questionTv : null;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding21 = get_binding();
                LinearLayout linearLayout = fragmentTeacherSurveyQuestionsBinding21 != null ? fragmentTeacherSurveyQuestionsBinding21.finalQuestionsLyt : null;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding22 = get_binding();
                if (fragmentTeacherSurveyQuestionsBinding22 != null && (textInputEditText20 = fragmentTeacherSurveyQuestionsBinding22.etRemarks) != null) {
                    textInputEditText20.setText(this.remarks);
                    Unit unit = Unit.INSTANCE;
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding23 = get_binding();
                if (fragmentTeacherSurveyQuestionsBinding23 != null && (textInputEditText19 = fragmentTeacherSurveyQuestionsBinding23.etStrength) != null) {
                    textInputEditText19.setText(this.strength);
                    Unit unit2 = Unit.INSTANCE;
                }
                this.flag = true;
            } else {
                int i5 = this.i;
                ArrayList<SurveyQuestion> arrayList4 = this.surveyResponse;
                Intrinsics.checkNotNull(arrayList4);
                if (i5 == arrayList4.size() - 3) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding24 = get_binding();
                    MaterialButton materialButton9 = fragmentTeacherSurveyQuestionsBinding24 != null ? fragmentTeacherSurveyQuestionsBinding24.nextBtn : null;
                    if (materialButton9 != null) {
                        materialButton9.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding25 = get_binding();
                    MaterialButton materialButton10 = fragmentTeacherSurveyQuestionsBinding25 != null ? fragmentTeacherSurveyQuestionsBinding25.finishBtn : null;
                    if (materialButton10 != null) {
                        materialButton10.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding26 = get_binding();
                    LinearLayout linearLayout2 = fragmentTeacherSurveyQuestionsBinding26 != null ? fragmentTeacherSurveyQuestionsBinding26.finalQuestionsLyt : null;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding27 = get_binding();
                    TextView textView5 = fragmentTeacherSurveyQuestionsBinding27 != null ? fragmentTeacherSurveyQuestionsBinding27.questionTv : null;
                    if (textView5 != null) {
                        textView5.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding28 = get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding28 != null && (textInputEditText14 = fragmentTeacherSurveyQuestionsBinding28.etRemarks) != null) {
                        textInputEditText14.setText(this.remarks);
                        Unit unit3 = Unit.INSTANCE;
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding29 = get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding29 != null && (textInputEditText13 = fragmentTeacherSurveyQuestionsBinding29.etStrength) != null) {
                        textInputEditText13.setText(this.strength);
                        Unit unit4 = Unit.INSTANCE;
                    }
                } else {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding30 = get_binding();
                    MaterialButton materialButton11 = fragmentTeacherSurveyQuestionsBinding30 != null ? fragmentTeacherSurveyQuestionsBinding30.nextBtn : null;
                    if (materialButton11 != null) {
                        materialButton11.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding31 = get_binding();
                    MaterialButton materialButton12 = fragmentTeacherSurveyQuestionsBinding31 != null ? fragmentTeacherSurveyQuestionsBinding31.finishBtn : null;
                    if (materialButton12 != null) {
                        materialButton12.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding32 = get_binding();
                    TextView textView6 = fragmentTeacherSurveyQuestionsBinding32 != null ? fragmentTeacherSurveyQuestionsBinding32.questionTv : null;
                    if (textView6 != null) {
                        textView6.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding33 = get_binding();
                    LinearLayout linearLayout3 = fragmentTeacherSurveyQuestionsBinding33 != null ? fragmentTeacherSurveyQuestionsBinding33.finalQuestionsLyt : null;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(8);
                    }
                }
            }
            try {
                ArrayList<SurveyQuestion> arrayList5 = this.surveyResponse;
                Intrinsics.checkNotNull(arrayList5);
                String required = arrayList5.get(this.i).getRequired();
                Intrinsics.checkNotNull(required);
                if (Intrinsics.areEqual(required, "true")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding34 = get_binding();
                    TextView textView7 = fragmentTeacherSurveyQuestionsBinding34 != null ? fragmentTeacherSurveyQuestionsBinding34.requiredTv : null;
                    if (textView7 != null) {
                        textView7.setVisibility(0);
                    }
                } else {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding35 = get_binding();
                    TextView textView8 = fragmentTeacherSurveyQuestionsBinding35 != null ? fragmentTeacherSurveyQuestionsBinding35.requiredTv : null;
                    if (textView8 != null) {
                        textView8.setVisibility(8);
                    }
                }
            } catch (NullPointerException unused) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding36 = get_binding();
                TextView textView9 = fragmentTeacherSurveyQuestionsBinding36 != null ? fragmentTeacherSurveyQuestionsBinding36.requiredTv : null;
                if (textView9 != null) {
                    textView9.setVisibility(8);
                }
            }
            ArrayList<SurveyQuestion> arrayList6 = this.surveyResponse;
            Intrinsics.checkNotNull(arrayList6);
            if (Intrinsics.areEqual(arrayList6.get(j).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                List<String> list = this.surveyAnswers;
                fragmentTeacherSurveyQuestionsBinding = get_binding();
                if (fragmentTeacherSurveyQuestionsBinding != null) {
                    text = null;
                } else {
                    text = null;
                }
                list.set(j, String.valueOf(text));
                fragmentTeacherSurveyQuestionsBinding2 = get_binding();
                if (fragmentTeacherSurveyQuestionsBinding2 != null) {
                    textInputEditText15.setText(this.surveyAnswers.get(this.i));
                    Unit unit5 = Unit.INSTANCE;
                }
            } else {
                ArrayList<SurveyQuestion> arrayList7 = this.surveyResponse;
                Intrinsics.checkNotNull(arrayList7);
                if (Intrinsics.areEqual(arrayList7.get(j).getType(), "2")) {
                    List<String> list2 = this.surveyAnswers;
                    fragmentTeacherSurveyQuestionsBinding = get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding != null || (textInputEditText16 = fragmentTeacherSurveyQuestionsBinding.etDescriptive) == null) {
                        text = null;
                    } else {
                        text = textInputEditText16.getText();
                    }
                    list2.set(j, String.valueOf(text));
                    fragmentTeacherSurveyQuestionsBinding2 = get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding2 != null && (textInputEditText15 = fragmentTeacherSurveyQuestionsBinding2.etDescriptive) != null) {
                        textInputEditText15.setText(this.surveyAnswers.get(this.i));
                        Unit unit6 = Unit.INSTANCE;
                    }
                }
            }
            getAdapter().addItems(this.surveyAnswers, Integer.parseInt(qNo), this.mandatoryQuestions, this.attendedOrNot, Integer.parseInt(qNo));
            try {
                ArrayList<SurveyQuestion> arrayList8 = this.surveyResponse;
                Intrinsics.checkNotNull(arrayList8);
                String required2 = arrayList8.get(this.i).getRequired();
                Intrinsics.checkNotNull(required2);
                if (Intrinsics.areEqual(required2, "true")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding37 = get_binding();
                    TextView textView10 = fragmentTeacherSurveyQuestionsBinding37 != null ? fragmentTeacherSurveyQuestionsBinding37.requiredTv : null;
                    if (textView10 != null) {
                        textView10.setVisibility(0);
                    }
                } else {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding38 = get_binding();
                    TextView textView11 = fragmentTeacherSurveyQuestionsBinding38 != null ? fragmentTeacherSurveyQuestionsBinding38.requiredTv : null;
                    if (textView11 != null) {
                        textView11.setVisibility(8);
                    }
                }
            } catch (NullPointerException unused2) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding39 = get_binding();
                TextView textView12 = fragmentTeacherSurveyQuestionsBinding39 != null ? fragmentTeacherSurveyQuestionsBinding39.requiredTv : null;
                if (textView12 != null) {
                    textView12.setVisibility(8);
                }
            }
            int i6 = this.i;
            ArrayList<SurveyQuestion> arrayList9 = this.surveyResponse;
            Intrinsics.checkNotNull(arrayList9);
            if (i6 <= arrayList9.size() - 3) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding40 = get_binding();
                TextView textView13 = fragmentTeacherSurveyQuestionsBinding40 != null ? fragmentTeacherSurveyQuestionsBinding40.teacherSurveyQuestion : null;
                if (textView13 != null) {
                    textView13.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding41 = get_binding();
                TextView textView14 = fragmentTeacherSurveyQuestionsBinding41 != null ? fragmentTeacherSurveyQuestionsBinding41.teacherSurveyQuestion : null;
                if (textView14 != null) {
                    ArrayList<SurveyQuestion> arrayList10 = this.surveyResponse;
                    Intrinsics.checkNotNull(arrayList10);
                    String question = arrayList10.get(this.i).getQuestion();
                    Intrinsics.checkNotNull(question);
                    textView14.setText(convertHtmlToString(question));
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding42 = get_binding();
                TextView textView15 = fragmentTeacherSurveyQuestionsBinding42 != null ? fragmentTeacherSurveyQuestionsBinding42.teacherSurveyQuestion : null;
                if (textView15 != null) {
                    ArrayList<SurveyQuestion> arrayList11 = this.surveyResponse;
                    Intrinsics.checkNotNull(arrayList11);
                    String question2 = arrayList11.get(this.i).getQuestion();
                    Intrinsics.checkNotNull(question2);
                    textView15.setText("Q) " + convertHtmlToString(question2));
                }
            }
            ArrayList<SurveyQuestion> arrayList12 = this.surveyResponse;
            Intrinsics.checkNotNull(arrayList12);
            if (Intrinsics.areEqual(arrayList12.get(this.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding43 = get_binding();
                TextView textView16 = fragmentTeacherSurveyQuestionsBinding43 != null ? fragmentTeacherSurveyQuestionsBinding43.teacherSurveyQuestionNo : null;
                if (textView16 != null) {
                    textView16.setText("Question " + (this.i + 1) + " (Multiple Choice)");
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding44 = get_binding();
                LinearLayout linearLayout4 = fragmentTeacherSurveyQuestionsBinding44 != null ? fragmentTeacherSurveyQuestionsBinding44.descriptiveAnswerLyt : null;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding45 = get_binding();
                LinearLayout linearLayout5 = fragmentTeacherSurveyQuestionsBinding45 != null ? fragmentTeacherSurveyQuestionsBinding45.multipleAnswerLyt : null;
                if (linearLayout5 != null) {
                    linearLayout5.setVisibility(0);
                }
                if (Intrinsics.areEqual(this.surveyAnswers.get(this.i), "")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding46 = get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding46 != null && (radioGroup2 = fragmentTeacherSurveyQuestionsBinding46.teacherSurveyQuestionsMultiple) != null) {
                        radioGroup2.clearCheck();
                        Unit unit7 = Unit.INSTANCE;
                    }
                } else if (Intrinsics.areEqual(this.surveyAnswers.get(this.i), "0")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding47 = get_binding();
                    RadioButton radioButton = fragmentTeacherSurveyQuestionsBinding47 != null ? fragmentTeacherSurveyQuestionsBinding47.option1 : null;
                    if (radioButton != null) {
                        radioButton.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this.surveyAnswers.get(this.i), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding48 = get_binding();
                    RadioButton radioButton2 = fragmentTeacherSurveyQuestionsBinding48 != null ? fragmentTeacherSurveyQuestionsBinding48.option2 : null;
                    if (radioButton2 != null) {
                        radioButton2.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this.surveyAnswers.get(this.i), "2")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding49 = get_binding();
                    RadioButton radioButton3 = fragmentTeacherSurveyQuestionsBinding49 != null ? fragmentTeacherSurveyQuestionsBinding49.option3 : null;
                    if (radioButton3 != null) {
                        radioButton3.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this.surveyAnswers.get(this.i), ExifInterface.GPS_MEASUREMENT_3D)) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding50 = get_binding();
                    RadioButton radioButton4 = fragmentTeacherSurveyQuestionsBinding50 != null ? fragmentTeacherSurveyQuestionsBinding50.option4 : null;
                    if (radioButton4 != null) {
                        radioButton4.setChecked(true);
                    }
                } else if (Intrinsics.areEqual(this.surveyAnswers.get(this.i), "4")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding51 = get_binding();
                    RadioButton radioButton5 = fragmentTeacherSurveyQuestionsBinding51 != null ? fragmentTeacherSurveyQuestionsBinding51.option5 : null;
                    if (radioButton5 != null) {
                        radioButton5.setChecked(true);
                    }
                }
                ArrayList<SurveyQuestion> arrayList13 = this.surveyResponse;
                Intrinsics.checkNotNull(arrayList13);
                ArrayList<String> option = arrayList13.get(this.i).getOption();
                Intrinsics.checkNotNull(option);
                if (option.size() == 2) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding52 = get_binding();
                    RadioButton radioButton6 = fragmentTeacherSurveyQuestionsBinding52 != null ? fragmentTeacherSurveyQuestionsBinding52.option1 : null;
                    if (radioButton6 != null) {
                        radioButton6.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding53 = get_binding();
                    RadioButton radioButton7 = fragmentTeacherSurveyQuestionsBinding53 != null ? fragmentTeacherSurveyQuestionsBinding53.option2 : null;
                    if (radioButton7 != null) {
                        radioButton7.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding54 = get_binding();
                    RadioButton radioButton8 = fragmentTeacherSurveyQuestionsBinding54 != null ? fragmentTeacherSurveyQuestionsBinding54.option3 : null;
                    if (radioButton8 != null) {
                        radioButton8.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding55 = get_binding();
                    RadioButton radioButton9 = fragmentTeacherSurveyQuestionsBinding55 != null ? fragmentTeacherSurveyQuestionsBinding55.option4 : null;
                    if (radioButton9 != null) {
                        radioButton9.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding56 = get_binding();
                    RadioButton radioButton10 = fragmentTeacherSurveyQuestionsBinding56 != null ? fragmentTeacherSurveyQuestionsBinding56.option5 : null;
                    if (radioButton10 != null) {
                        radioButton10.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding57 = get_binding();
                    RadioButton radioButton11 = fragmentTeacherSurveyQuestionsBinding57 != null ? fragmentTeacherSurveyQuestionsBinding57.option1 : null;
                    if (radioButton11 != null) {
                        ArrayList<SurveyQuestion> arrayList14 = this.surveyResponse;
                        Intrinsics.checkNotNull(arrayList14);
                        ArrayList<String> option2 = arrayList14.get(this.i).getOption();
                        Intrinsics.checkNotNull(option2);
                        String str = option2.get(0);
                        Intrinsics.checkNotNullExpressionValue(str, "surveyResponse!![i].option!![0]");
                        radioButton11.setText(convertHtmlToString(str));
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding58 = get_binding();
                    RadioButton radioButton12 = fragmentTeacherSurveyQuestionsBinding58 != null ? fragmentTeacherSurveyQuestionsBinding58.option2 : null;
                    if (radioButton12 == null) {
                        return;
                    }
                    ArrayList<SurveyQuestion> arrayList15 = this.surveyResponse;
                    Intrinsics.checkNotNull(arrayList15);
                    ArrayList<String> option3 = arrayList15.get(this.i).getOption();
                    Intrinsics.checkNotNull(option3);
                    String str2 = option3.get(1);
                    Intrinsics.checkNotNullExpressionValue(str2, "surveyResponse!![i].option!![1]");
                    radioButton12.setText(convertHtmlToString(str2));
                    return;
                }
                ArrayList<SurveyQuestion> arrayList16 = this.surveyResponse;
                Intrinsics.checkNotNull(arrayList16);
                ArrayList<String> option4 = arrayList16.get(this.i).getOption();
                Intrinsics.checkNotNull(option4);
                if (option4.size() == 3) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding59 = get_binding();
                    RadioButton radioButton13 = fragmentTeacherSurveyQuestionsBinding59 != null ? fragmentTeacherSurveyQuestionsBinding59.option1 : null;
                    if (radioButton13 != null) {
                        radioButton13.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding60 = get_binding();
                    RadioButton radioButton14 = fragmentTeacherSurveyQuestionsBinding60 != null ? fragmentTeacherSurveyQuestionsBinding60.option2 : null;
                    if (radioButton14 != null) {
                        radioButton14.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding61 = get_binding();
                    RadioButton radioButton15 = fragmentTeacherSurveyQuestionsBinding61 != null ? fragmentTeacherSurveyQuestionsBinding61.option3 : null;
                    if (radioButton15 != null) {
                        radioButton15.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding62 = get_binding();
                    RadioButton radioButton16 = fragmentTeacherSurveyQuestionsBinding62 != null ? fragmentTeacherSurveyQuestionsBinding62.option4 : null;
                    if (radioButton16 != null) {
                        radioButton16.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding63 = get_binding();
                    RadioButton radioButton17 = fragmentTeacherSurveyQuestionsBinding63 != null ? fragmentTeacherSurveyQuestionsBinding63.option5 : null;
                    if (radioButton17 != null) {
                        radioButton17.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding64 = get_binding();
                    RadioButton radioButton18 = fragmentTeacherSurveyQuestionsBinding64 != null ? fragmentTeacherSurveyQuestionsBinding64.option1 : null;
                    if (radioButton18 != null) {
                        ArrayList<SurveyQuestion> arrayList17 = this.surveyResponse;
                        Intrinsics.checkNotNull(arrayList17);
                        ArrayList<String> option5 = arrayList17.get(this.i).getOption();
                        Intrinsics.checkNotNull(option5);
                        String str3 = option5.get(0);
                        Intrinsics.checkNotNullExpressionValue(str3, "surveyResponse!![i].option!![0]");
                        radioButton18.setText(convertHtmlToString(str3));
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding65 = get_binding();
                    RadioButton radioButton19 = fragmentTeacherSurveyQuestionsBinding65 != null ? fragmentTeacherSurveyQuestionsBinding65.option2 : null;
                    if (radioButton19 != null) {
                        ArrayList<SurveyQuestion> arrayList18 = this.surveyResponse;
                        Intrinsics.checkNotNull(arrayList18);
                        ArrayList<String> option6 = arrayList18.get(this.i).getOption();
                        Intrinsics.checkNotNull(option6);
                        String str4 = option6.get(1);
                        Intrinsics.checkNotNullExpressionValue(str4, "surveyResponse!![i].option!![1]");
                        radioButton19.setText(convertHtmlToString(str4));
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding66 = get_binding();
                    RadioButton radioButton20 = fragmentTeacherSurveyQuestionsBinding66 != null ? fragmentTeacherSurveyQuestionsBinding66.option3 : null;
                    if (radioButton20 == null) {
                        return;
                    }
                    ArrayList<SurveyQuestion> arrayList19 = this.surveyResponse;
                    Intrinsics.checkNotNull(arrayList19);
                    ArrayList<String> option7 = arrayList19.get(this.i).getOption();
                    Intrinsics.checkNotNull(option7);
                    String str5 = option7.get(2);
                    Intrinsics.checkNotNullExpressionValue(str5, "surveyResponse!![i].option!![2]");
                    radioButton20.setText(convertHtmlToString(str5));
                    return;
                }
                ArrayList<SurveyQuestion> arrayList20 = this.surveyResponse;
                Intrinsics.checkNotNull(arrayList20);
                ArrayList<String> option8 = arrayList20.get(this.i).getOption();
                Intrinsics.checkNotNull(option8);
                if (option8.size() == 4) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding67 = get_binding();
                    RadioButton radioButton21 = fragmentTeacherSurveyQuestionsBinding67 != null ? fragmentTeacherSurveyQuestionsBinding67.option1 : null;
                    if (radioButton21 != null) {
                        radioButton21.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding68 = get_binding();
                    RadioButton radioButton22 = fragmentTeacherSurveyQuestionsBinding68 != null ? fragmentTeacherSurveyQuestionsBinding68.option2 : null;
                    if (radioButton22 != null) {
                        radioButton22.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding69 = get_binding();
                    RadioButton radioButton23 = fragmentTeacherSurveyQuestionsBinding69 != null ? fragmentTeacherSurveyQuestionsBinding69.option3 : null;
                    if (radioButton23 != null) {
                        radioButton23.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding70 = get_binding();
                    RadioButton radioButton24 = fragmentTeacherSurveyQuestionsBinding70 != null ? fragmentTeacherSurveyQuestionsBinding70.option4 : null;
                    if (radioButton24 != null) {
                        radioButton24.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding71 = get_binding();
                    RadioButton radioButton25 = fragmentTeacherSurveyQuestionsBinding71 != null ? fragmentTeacherSurveyQuestionsBinding71.option5 : null;
                    if (radioButton25 != null) {
                        radioButton25.setVisibility(8);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding72 = get_binding();
                    RadioButton radioButton26 = fragmentTeacherSurveyQuestionsBinding72 != null ? fragmentTeacherSurveyQuestionsBinding72.option1 : null;
                    if (radioButton26 != null) {
                        ArrayList<SurveyQuestion> arrayList21 = this.surveyResponse;
                        Intrinsics.checkNotNull(arrayList21);
                        ArrayList<String> option9 = arrayList21.get(this.i).getOption();
                        Intrinsics.checkNotNull(option9);
                        String str6 = option9.get(0);
                        Intrinsics.checkNotNullExpressionValue(str6, "surveyResponse!![i].option!![0]");
                        radioButton26.setText(convertHtmlToString(str6));
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding73 = get_binding();
                    RadioButton radioButton27 = fragmentTeacherSurveyQuestionsBinding73 != null ? fragmentTeacherSurveyQuestionsBinding73.option2 : null;
                    if (radioButton27 != null) {
                        ArrayList<SurveyQuestion> arrayList22 = this.surveyResponse;
                        Intrinsics.checkNotNull(arrayList22);
                        ArrayList<String> option10 = arrayList22.get(this.i).getOption();
                        Intrinsics.checkNotNull(option10);
                        String str7 = option10.get(1);
                        Intrinsics.checkNotNullExpressionValue(str7, "surveyResponse!![i].option!![1]");
                        radioButton27.setText(convertHtmlToString(str7));
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding74 = get_binding();
                    RadioButton radioButton28 = fragmentTeacherSurveyQuestionsBinding74 != null ? fragmentTeacherSurveyQuestionsBinding74.option3 : null;
                    if (radioButton28 != null) {
                        ArrayList<SurveyQuestion> arrayList23 = this.surveyResponse;
                        Intrinsics.checkNotNull(arrayList23);
                        ArrayList<String> option11 = arrayList23.get(this.i).getOption();
                        Intrinsics.checkNotNull(option11);
                        String str8 = option11.get(2);
                        Intrinsics.checkNotNullExpressionValue(str8, "surveyResponse!![i].option!![2]");
                        radioButton28.setText(convertHtmlToString(str8));
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding75 = get_binding();
                    RadioButton radioButton29 = fragmentTeacherSurveyQuestionsBinding75 != null ? fragmentTeacherSurveyQuestionsBinding75.option4 : null;
                    if (radioButton29 == null) {
                        return;
                    }
                    ArrayList<SurveyQuestion> arrayList24 = this.surveyResponse;
                    Intrinsics.checkNotNull(arrayList24);
                    ArrayList<String> option12 = arrayList24.get(this.i).getOption();
                    Intrinsics.checkNotNull(option12);
                    String str9 = option12.get(3);
                    Intrinsics.checkNotNullExpressionValue(str9, "surveyResponse!![i].option!![3]");
                    radioButton29.setText(convertHtmlToString(str9));
                    return;
                }
                ArrayList<SurveyQuestion> arrayList25 = this.surveyResponse;
                Intrinsics.checkNotNull(arrayList25);
                ArrayList<String> option13 = arrayList25.get(this.i).getOption();
                Intrinsics.checkNotNull(option13);
                if (option13.size() == 5) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding76 = get_binding();
                    RadioButton radioButton30 = fragmentTeacherSurveyQuestionsBinding76 != null ? fragmentTeacherSurveyQuestionsBinding76.option1 : null;
                    if (radioButton30 != null) {
                        radioButton30.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding77 = get_binding();
                    RadioButton radioButton31 = fragmentTeacherSurveyQuestionsBinding77 != null ? fragmentTeacherSurveyQuestionsBinding77.option2 : null;
                    if (radioButton31 != null) {
                        radioButton31.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding78 = get_binding();
                    RadioButton radioButton32 = fragmentTeacherSurveyQuestionsBinding78 != null ? fragmentTeacherSurveyQuestionsBinding78.option3 : null;
                    if (radioButton32 != null) {
                        radioButton32.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding79 = get_binding();
                    RadioButton radioButton33 = fragmentTeacherSurveyQuestionsBinding79 != null ? fragmentTeacherSurveyQuestionsBinding79.option4 : null;
                    if (radioButton33 != null) {
                        radioButton33.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding80 = get_binding();
                    RadioButton radioButton34 = fragmentTeacherSurveyQuestionsBinding80 != null ? fragmentTeacherSurveyQuestionsBinding80.option5 : null;
                    if (radioButton34 != null) {
                        radioButton34.setVisibility(0);
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding81 = get_binding();
                    RadioButton radioButton35 = fragmentTeacherSurveyQuestionsBinding81 != null ? fragmentTeacherSurveyQuestionsBinding81.option1 : null;
                    if (radioButton35 != null) {
                        ArrayList<SurveyQuestion> arrayList26 = this.surveyResponse;
                        Intrinsics.checkNotNull(arrayList26);
                        ArrayList<String> option14 = arrayList26.get(this.i).getOption();
                        Intrinsics.checkNotNull(option14);
                        String str10 = option14.get(0);
                        Intrinsics.checkNotNullExpressionValue(str10, "surveyResponse!![i].option!![0]");
                        radioButton35.setText(convertHtmlToString(str10));
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding82 = get_binding();
                    RadioButton radioButton36 = fragmentTeacherSurveyQuestionsBinding82 != null ? fragmentTeacherSurveyQuestionsBinding82.option2 : null;
                    if (radioButton36 != null) {
                        ArrayList<SurveyQuestion> arrayList27 = this.surveyResponse;
                        Intrinsics.checkNotNull(arrayList27);
                        ArrayList<String> option15 = arrayList27.get(this.i).getOption();
                        Intrinsics.checkNotNull(option15);
                        String str11 = option15.get(1);
                        Intrinsics.checkNotNullExpressionValue(str11, "surveyResponse!![i].option!![1]");
                        radioButton36.setText(convertHtmlToString(str11));
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding83 = get_binding();
                    RadioButton radioButton37 = fragmentTeacherSurveyQuestionsBinding83 != null ? fragmentTeacherSurveyQuestionsBinding83.option3 : null;
                    if (radioButton37 != null) {
                        ArrayList<SurveyQuestion> arrayList28 = this.surveyResponse;
                        Intrinsics.checkNotNull(arrayList28);
                        ArrayList<String> option16 = arrayList28.get(this.i).getOption();
                        Intrinsics.checkNotNull(option16);
                        String str12 = option16.get(2);
                        Intrinsics.checkNotNullExpressionValue(str12, "surveyResponse!![i].option!![2]");
                        radioButton37.setText(convertHtmlToString(str12));
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding84 = get_binding();
                    RadioButton radioButton38 = fragmentTeacherSurveyQuestionsBinding84 != null ? fragmentTeacherSurveyQuestionsBinding84.option4 : null;
                    if (radioButton38 != null) {
                        ArrayList<SurveyQuestion> arrayList29 = this.surveyResponse;
                        Intrinsics.checkNotNull(arrayList29);
                        ArrayList<String> option17 = arrayList29.get(this.i).getOption();
                        Intrinsics.checkNotNull(option17);
                        String str13 = option17.get(3);
                        Intrinsics.checkNotNullExpressionValue(str13, "surveyResponse!![i].option!![3]");
                        radioButton38.setText(convertHtmlToString(str13));
                    }
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding85 = get_binding();
                    RadioButton radioButton39 = fragmentTeacherSurveyQuestionsBinding85 != null ? fragmentTeacherSurveyQuestionsBinding85.option5 : null;
                    if (radioButton39 == null) {
                        return;
                    }
                    ArrayList<SurveyQuestion> arrayList30 = this.surveyResponse;
                    Intrinsics.checkNotNull(arrayList30);
                    ArrayList<String> option18 = arrayList30.get(this.i).getOption();
                    Intrinsics.checkNotNull(option18);
                    String str14 = option18.get(4);
                    Intrinsics.checkNotNullExpressionValue(str14, "surveyResponse!![i].option!![4]");
                    radioButton39.setText(convertHtmlToString(str14));
                    return;
                }
                return;
            }
            ArrayList<SurveyQuestion> arrayList31 = this.surveyResponse;
            Intrinsics.checkNotNull(arrayList31);
            if (Intrinsics.areEqual(arrayList31.get(this.i).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
                if (!Intrinsics.areEqual(this.surveyAnswers.get(this.i), "")) {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding86 = get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding86 != null && (textInputEditText18 = fragmentTeacherSurveyQuestionsBinding86.etDescriptive) != null) {
                        textInputEditText18.setText(this.surveyAnswers.get(this.i));
                        Unit unit8 = Unit.INSTANCE;
                    }
                } else {
                    FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding87 = get_binding();
                    if (fragmentTeacherSurveyQuestionsBinding87 != null && (textInputEditText17 = fragmentTeacherSurveyQuestionsBinding87.etDescriptive) != null) {
                        textInputEditText17.setText("");
                        Unit unit9 = Unit.INSTANCE;
                    }
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding88 = get_binding();
                TextView textView17 = fragmentTeacherSurveyQuestionsBinding88 != null ? fragmentTeacherSurveyQuestionsBinding88.teacherSurveyQuestionNo : null;
                if (textView17 != null) {
                    textView17.setText("Question " + (this.i + 1) + " (Descriptive)");
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding89 = get_binding();
                LinearLayout linearLayout6 = fragmentTeacherSurveyQuestionsBinding89 != null ? fragmentTeacherSurveyQuestionsBinding89.descriptiveAnswerLyt : null;
                if (linearLayout6 != null) {
                    linearLayout6.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding90 = get_binding();
                LinearLayout linearLayout7 = fragmentTeacherSurveyQuestionsBinding90 != null ? fragmentTeacherSurveyQuestionsBinding90.multipleAnswerLyt : null;
                if (linearLayout7 != null) {
                    linearLayout7.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding91 = get_binding();
                TextView textView18 = fragmentTeacherSurveyQuestionsBinding91 != null ? fragmentTeacherSurveyQuestionsBinding91.teacherSurveyQuestion : null;
                if (textView18 == null) {
                    return;
                }
                ArrayList<SurveyQuestion> arrayList32 = this.surveyResponse;
                Intrinsics.checkNotNull(arrayList32);
                String question3 = arrayList32.get(this.i).getQuestion();
                Intrinsics.checkNotNull(question3);
                textView18.setText("Q ) " + convertHtmlToString(question3));
                return;
            }
            return;
        }
        int i7 = Integer.parseInt(qNo);
        this.i = i7;
        this.attendedOrNot.set(i7, "YES");
        FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding92 = get_binding();
        TextView textView19 = fragmentTeacherSurveyQuestionsBinding92 != null ? fragmentTeacherSurveyQuestionsBinding92.questionTv : null;
        if (textView19 != null) {
            int i8 = this.i + 1;
            ArrayList<SurveyQuestion> arrayList33 = this.surveyResponse;
            Intrinsics.checkNotNull(arrayList33);
            textView19.setText(i8 + RemoteSettings.FORWARD_SLASH_STRING + (arrayList33.size() - 1));
        }
        int i9 = this.i;
        ArrayList<SurveyQuestion> arrayList34 = this.surveyResponse;
        Intrinsics.checkNotNull(arrayList34);
        if (i9 == arrayList34.size() - 3) {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding93 = get_binding();
            System.out.println((Object) String.valueOf((fragmentTeacherSurveyQuestionsBinding93 == null || (textInputEditText12 = fragmentTeacherSurveyQuestionsBinding93.etDescriptive) == null) ? null : textInputEditText12.getText()));
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding94 = get_binding();
            this.strength = String.valueOf((fragmentTeacherSurveyQuestionsBinding94 == null || (textInputEditText11 = fragmentTeacherSurveyQuestionsBinding94.etStrength) == null) ? null : textInputEditText11.getText());
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding95 = get_binding();
            this.remarks = String.valueOf((fragmentTeacherSurveyQuestionsBinding95 == null || (textInputEditText10 = fragmentTeacherSurveyQuestionsBinding95.etRemarks) == null) ? null : textInputEditText10.getText());
            System.out.println((Object) "tech");
            System.out.println(this.i + 1);
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding96 = get_binding();
            String strValueOf2 = String.valueOf((fragmentTeacherSurveyQuestionsBinding96 == null || (textInputEditText9 = fragmentTeacherSurveyQuestionsBinding96.etDescriptive) == null) ? null : textInputEditText9.getText());
            this.lastDesc = strValueOf2;
            System.out.println((Object) strValueOf2);
            System.out.println((Object) "tech");
        }
        if (this.i == 0) {
            this.i = 0;
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding97 = get_binding();
            MaterialButton materialButton13 = fragmentTeacherSurveyQuestionsBinding97 != null ? fragmentTeacherSurveyQuestionsBinding97.backBtn : null;
            if (materialButton13 != null) {
                materialButton13.setVisibility(4);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding98 = get_binding();
            MaterialButton materialButton14 = fragmentTeacherSurveyQuestionsBinding98 != null ? fragmentTeacherSurveyQuestionsBinding98.nextBtn : null;
            if (materialButton14 != null) {
                materialButton14.setVisibility(0);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding99 = get_binding();
            MaterialButton materialButton15 = fragmentTeacherSurveyQuestionsBinding99 != null ? fragmentTeacherSurveyQuestionsBinding99.finishBtn : null;
            if (materialButton15 != null) {
                materialButton15.setVisibility(8);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding100 = get_binding();
            TextView textView20 = fragmentTeacherSurveyQuestionsBinding100 != null ? fragmentTeacherSurveyQuestionsBinding100.questionTv : null;
            if (textView20 != null) {
                textView20.setVisibility(0);
            }
        } else {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding101 = get_binding();
            MaterialButton materialButton16 = fragmentTeacherSurveyQuestionsBinding101 != null ? fragmentTeacherSurveyQuestionsBinding101.backBtn : null;
            if (materialButton16 != null) {
                materialButton16.setVisibility(0);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding102 = get_binding();
            MaterialButton materialButton17 = fragmentTeacherSurveyQuestionsBinding102 != null ? fragmentTeacherSurveyQuestionsBinding102.nextBtn : null;
            if (materialButton17 != null) {
                materialButton17.setVisibility(0);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding103 = get_binding();
            MaterialButton materialButton18 = fragmentTeacherSurveyQuestionsBinding103 != null ? fragmentTeacherSurveyQuestionsBinding103.finishBtn : null;
            if (materialButton18 != null) {
                materialButton18.setVisibility(8);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding104 = get_binding();
            TextView textView21 = fragmentTeacherSurveyQuestionsBinding104 != null ? fragmentTeacherSurveyQuestionsBinding104.questionTv : null;
            if (textView21 != null) {
                textView21.setVisibility(0);
            }
        }
        int i10 = this.i;
        ArrayList<SurveyQuestion> arrayList35 = this.surveyResponse;
        Intrinsics.checkNotNull(arrayList35);
        if (i10 > arrayList35.size() - 2) {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding105 = get_binding();
            MaterialButton materialButton19 = fragmentTeacherSurveyQuestionsBinding105 != null ? fragmentTeacherSurveyQuestionsBinding105.nextBtn : null;
            if (materialButton19 != null) {
                materialButton19.setVisibility(8);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding106 = get_binding();
            MaterialButton materialButton20 = fragmentTeacherSurveyQuestionsBinding106 != null ? fragmentTeacherSurveyQuestionsBinding106.finishBtn : null;
            if (materialButton20 != null) {
                materialButton20.setVisibility(0);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding107 = get_binding();
            TextView textView22 = fragmentTeacherSurveyQuestionsBinding107 != null ? fragmentTeacherSurveyQuestionsBinding107.questionTv : null;
            if (textView22 != null) {
                textView22.setVisibility(8);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding108 = get_binding();
            LinearLayout linearLayout8 = fragmentTeacherSurveyQuestionsBinding108 != null ? fragmentTeacherSurveyQuestionsBinding108.finalQuestionsLyt : null;
            if (linearLayout8 != null) {
                linearLayout8.setVisibility(0);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding109 = get_binding();
            if (fragmentTeacherSurveyQuestionsBinding109 != null && (textInputEditText8 = fragmentTeacherSurveyQuestionsBinding109.etRemarks) != null) {
                textInputEditText8.setText(this.remarks);
                Unit unit10 = Unit.INSTANCE;
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding110 = get_binding();
            if (fragmentTeacherSurveyQuestionsBinding110 != null && (textInputEditText7 = fragmentTeacherSurveyQuestionsBinding110.etStrength) != null) {
                textInputEditText7.setText(this.strength);
                Unit unit11 = Unit.INSTANCE;
            }
            this.flag = true;
        } else {
            int i11 = this.i;
            ArrayList<SurveyQuestion> arrayList36 = this.surveyResponse;
            Intrinsics.checkNotNull(arrayList36);
            if (i11 == arrayList36.size() - 2) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding111 = get_binding();
                MaterialButton materialButton21 = fragmentTeacherSurveyQuestionsBinding111 != null ? fragmentTeacherSurveyQuestionsBinding111.nextBtn : null;
                if (materialButton21 != null) {
                    materialButton21.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding112 = get_binding();
                MaterialButton materialButton22 = fragmentTeacherSurveyQuestionsBinding112 != null ? fragmentTeacherSurveyQuestionsBinding112.finishBtn : null;
                if (materialButton22 != null) {
                    materialButton22.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding113 = get_binding();
                LinearLayout linearLayout9 = fragmentTeacherSurveyQuestionsBinding113 != null ? fragmentTeacherSurveyQuestionsBinding113.finalQuestionsLyt : null;
                if (linearLayout9 != null) {
                    linearLayout9.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding114 = get_binding();
                TextView textView23 = fragmentTeacherSurveyQuestionsBinding114 != null ? fragmentTeacherSurveyQuestionsBinding114.questionTv : null;
                if (textView23 != null) {
                    textView23.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding115 = get_binding();
                if (fragmentTeacherSurveyQuestionsBinding115 != null && (textInputEditText2 = fragmentTeacherSurveyQuestionsBinding115.etRemarks) != null) {
                    textInputEditText2.setText(this.remarks);
                    Unit unit12 = Unit.INSTANCE;
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding116 = get_binding();
                if (fragmentTeacherSurveyQuestionsBinding116 != null && (textInputEditText = fragmentTeacherSurveyQuestionsBinding116.etStrength) != null) {
                    textInputEditText.setText(this.strength);
                    Unit unit13 = Unit.INSTANCE;
                }
            } else {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding117 = get_binding();
                MaterialButton materialButton23 = fragmentTeacherSurveyQuestionsBinding117 != null ? fragmentTeacherSurveyQuestionsBinding117.nextBtn : null;
                if (materialButton23 != null) {
                    materialButton23.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding118 = get_binding();
                MaterialButton materialButton24 = fragmentTeacherSurveyQuestionsBinding118 != null ? fragmentTeacherSurveyQuestionsBinding118.finishBtn : null;
                if (materialButton24 != null) {
                    materialButton24.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding119 = get_binding();
                TextView textView24 = fragmentTeacherSurveyQuestionsBinding119 != null ? fragmentTeacherSurveyQuestionsBinding119.questionTv : null;
                if (textView24 != null) {
                    textView24.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding120 = get_binding();
                LinearLayout linearLayout10 = fragmentTeacherSurveyQuestionsBinding120 != null ? fragmentTeacherSurveyQuestionsBinding120.finalQuestionsLyt : null;
                if (linearLayout10 != null) {
                    linearLayout10.setVisibility(8);
                }
            }
        }
        try {
            ArrayList<SurveyQuestion> arrayList37 = this.surveyResponse;
            Intrinsics.checkNotNull(arrayList37);
            String required3 = arrayList37.get(this.i).getRequired();
            Intrinsics.checkNotNull(required3);
            if (Intrinsics.areEqual(required3, "true")) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding121 = get_binding();
                TextView textView25 = fragmentTeacherSurveyQuestionsBinding121 != null ? fragmentTeacherSurveyQuestionsBinding121.requiredTv : null;
                if (textView25 != null) {
                    textView25.setVisibility(0);
                }
            } else {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding122 = get_binding();
                TextView textView26 = fragmentTeacherSurveyQuestionsBinding122 != null ? fragmentTeacherSurveyQuestionsBinding122.requiredTv : null;
                if (textView26 != null) {
                    textView26.setVisibility(8);
                }
            }
        } catch (NullPointerException unused3) {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding123 = get_binding();
            TextView textView27 = fragmentTeacherSurveyQuestionsBinding123 != null ? fragmentTeacherSurveyQuestionsBinding123.requiredTv : null;
            if (textView27 != null) {
                textView27.setVisibility(8);
            }
        }
        ArrayList<SurveyQuestion> arrayList38 = this.surveyResponse;
        Intrinsics.checkNotNull(arrayList38);
        if (Intrinsics.areEqual(arrayList38.get(j).getType(), ExifInterface.GPS_MEASUREMENT_3D)) {
            List<String> list3 = this.surveyAnswers;
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding124 = get_binding();
            list3.set(j, String.valueOf((fragmentTeacherSurveyQuestionsBinding124 == null || (textInputEditText6 = fragmentTeacherSurveyQuestionsBinding124.etDescriptive) == null) ? null : textInputEditText6.getText()));
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding125 = get_binding();
            if (fragmentTeacherSurveyQuestionsBinding125 != null && (textInputEditText5 = fragmentTeacherSurveyQuestionsBinding125.etDescriptive) != null) {
                textInputEditText5.setText(this.surveyAnswers.get(this.i));
                Unit unit14 = Unit.INSTANCE;
            }
        }
        getAdapter().addItems(this.surveyAnswers, Integer.parseInt(qNo), this.mandatoryQuestions, this.attendedOrNot, Integer.parseInt(qNo));
        try {
            ArrayList<SurveyQuestion> arrayList39 = this.surveyResponse;
            Intrinsics.checkNotNull(arrayList39);
            String required4 = arrayList39.get(this.i).getRequired();
            Intrinsics.checkNotNull(required4);
            if (Intrinsics.areEqual(required4, "true")) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding126 = get_binding();
                TextView textView28 = fragmentTeacherSurveyQuestionsBinding126 != null ? fragmentTeacherSurveyQuestionsBinding126.requiredTv : null;
                if (textView28 != null) {
                    textView28.setVisibility(0);
                }
            } else {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding127 = get_binding();
                TextView textView29 = fragmentTeacherSurveyQuestionsBinding127 != null ? fragmentTeacherSurveyQuestionsBinding127.requiredTv : null;
                if (textView29 != null) {
                    textView29.setVisibility(8);
                }
            }
        } catch (NullPointerException unused4) {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding128 = get_binding();
            TextView textView30 = fragmentTeacherSurveyQuestionsBinding128 != null ? fragmentTeacherSurveyQuestionsBinding128.requiredTv : null;
            if (textView30 != null) {
                textView30.setVisibility(8);
            }
        }
        int i12 = this.i;
        ArrayList<SurveyQuestion> arrayList40 = this.surveyResponse;
        Intrinsics.checkNotNull(arrayList40);
        if (i12 <= arrayList40.size() - 2) {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding129 = get_binding();
            TextView textView31 = fragmentTeacherSurveyQuestionsBinding129 != null ? fragmentTeacherSurveyQuestionsBinding129.teacherSurveyQuestion : null;
            if (textView31 != null) {
                textView31.setVisibility(0);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding130 = get_binding();
            TextView textView32 = fragmentTeacherSurveyQuestionsBinding130 != null ? fragmentTeacherSurveyQuestionsBinding130.teacherSurveyQuestion : null;
            if (textView32 != null) {
                ArrayList<SurveyQuestion> arrayList41 = this.surveyResponse;
                Intrinsics.checkNotNull(arrayList41);
                String question4 = arrayList41.get(this.i).getQuestion();
                Intrinsics.checkNotNull(question4);
                textView32.setText(convertHtmlToString(question4));
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding131 = get_binding();
            TextView textView33 = fragmentTeacherSurveyQuestionsBinding131 != null ? fragmentTeacherSurveyQuestionsBinding131.teacherSurveyQuestion : null;
            if (textView33 != null) {
                ArrayList<SurveyQuestion> arrayList42 = this.surveyResponse;
                Intrinsics.checkNotNull(arrayList42);
                String question5 = arrayList42.get(this.i).getQuestion();
                Intrinsics.checkNotNull(question5);
                textView33.setText("Q) " + convertHtmlToString(question5));
            }
        }
        ArrayList<SurveyQuestion> arrayList43 = this.surveyResponse;
        Intrinsics.checkNotNull(arrayList43);
        if (Intrinsics.areEqual(arrayList43.get(this.i).getType(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding132 = get_binding();
            TextView textView34 = fragmentTeacherSurveyQuestionsBinding132 != null ? fragmentTeacherSurveyQuestionsBinding132.teacherSurveyQuestionNo : null;
            if (textView34 != null) {
                textView34.setText("Question " + (this.i + 1) + " (Multiple Choice)");
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding133 = get_binding();
            LinearLayout linearLayout11 = fragmentTeacherSurveyQuestionsBinding133 != null ? fragmentTeacherSurveyQuestionsBinding133.descriptiveAnswerLyt : null;
            if (linearLayout11 != null) {
                linearLayout11.setVisibility(8);
            }
            FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding134 = get_binding();
            LinearLayout linearLayout12 = fragmentTeacherSurveyQuestionsBinding134 != null ? fragmentTeacherSurveyQuestionsBinding134.multipleAnswerLyt : null;
            if (linearLayout12 != null) {
                linearLayout12.setVisibility(0);
            }
            if (Intrinsics.areEqual(this.surveyAnswers.get(this.i), "")) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding135 = get_binding();
                if (fragmentTeacherSurveyQuestionsBinding135 != null && (radioGroup = fragmentTeacherSurveyQuestionsBinding135.teacherSurveyQuestionsMultiple) != null) {
                    radioGroup.clearCheck();
                    Unit unit15 = Unit.INSTANCE;
                }
            } else if (Intrinsics.areEqual(this.surveyAnswers.get(this.i), "0")) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding136 = get_binding();
                RadioButton radioButton40 = fragmentTeacherSurveyQuestionsBinding136 != null ? fragmentTeacherSurveyQuestionsBinding136.option1 : null;
                if (radioButton40 != null) {
                    radioButton40.setChecked(true);
                }
            } else if (Intrinsics.areEqual(this.surveyAnswers.get(this.i), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE)) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding137 = get_binding();
                RadioButton radioButton41 = fragmentTeacherSurveyQuestionsBinding137 != null ? fragmentTeacherSurveyQuestionsBinding137.option2 : null;
                if (radioButton41 != null) {
                    radioButton41.setChecked(true);
                }
            } else if (Intrinsics.areEqual(this.surveyAnswers.get(this.i), "2")) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding138 = get_binding();
                RadioButton radioButton42 = fragmentTeacherSurveyQuestionsBinding138 != null ? fragmentTeacherSurveyQuestionsBinding138.option3 : null;
                if (radioButton42 != null) {
                    radioButton42.setChecked(true);
                }
            } else if (Intrinsics.areEqual(this.surveyAnswers.get(this.i), ExifInterface.GPS_MEASUREMENT_3D)) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding139 = get_binding();
                RadioButton radioButton43 = fragmentTeacherSurveyQuestionsBinding139 != null ? fragmentTeacherSurveyQuestionsBinding139.option4 : null;
                if (radioButton43 != null) {
                    radioButton43.setChecked(true);
                }
            } else if (Intrinsics.areEqual(this.surveyAnswers.get(this.i), "4")) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding140 = get_binding();
                RadioButton radioButton44 = fragmentTeacherSurveyQuestionsBinding140 != null ? fragmentTeacherSurveyQuestionsBinding140.option5 : null;
                if (radioButton44 != null) {
                    radioButton44.setChecked(true);
                }
            }
            ArrayList<SurveyQuestion> arrayList44 = this.surveyResponse;
            Intrinsics.checkNotNull(arrayList44);
            ArrayList<String> option19 = arrayList44.get(this.i).getOption();
            Intrinsics.checkNotNull(option19);
            if (option19.size() == 2) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding141 = get_binding();
                RadioButton radioButton45 = fragmentTeacherSurveyQuestionsBinding141 != null ? fragmentTeacherSurveyQuestionsBinding141.option1 : null;
                if (radioButton45 != null) {
                    radioButton45.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding142 = get_binding();
                RadioButton radioButton46 = fragmentTeacherSurveyQuestionsBinding142 != null ? fragmentTeacherSurveyQuestionsBinding142.option2 : null;
                if (radioButton46 != null) {
                    radioButton46.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding143 = get_binding();
                RadioButton radioButton47 = fragmentTeacherSurveyQuestionsBinding143 != null ? fragmentTeacherSurveyQuestionsBinding143.option3 : null;
                if (radioButton47 != null) {
                    radioButton47.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding144 = get_binding();
                RadioButton radioButton48 = fragmentTeacherSurveyQuestionsBinding144 != null ? fragmentTeacherSurveyQuestionsBinding144.option4 : null;
                if (radioButton48 != null) {
                    radioButton48.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding145 = get_binding();
                RadioButton radioButton49 = fragmentTeacherSurveyQuestionsBinding145 != null ? fragmentTeacherSurveyQuestionsBinding145.option5 : null;
                if (radioButton49 != null) {
                    radioButton49.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding146 = get_binding();
                RadioButton radioButton50 = fragmentTeacherSurveyQuestionsBinding146 != null ? fragmentTeacherSurveyQuestionsBinding146.option1 : null;
                if (radioButton50 != null) {
                    ArrayList<SurveyQuestion> arrayList45 = this.surveyResponse;
                    Intrinsics.checkNotNull(arrayList45);
                    ArrayList<String> option20 = arrayList45.get(this.i).getOption();
                    Intrinsics.checkNotNull(option20);
                    String str15 = option20.get(0);
                    Intrinsics.checkNotNullExpressionValue(str15, "surveyResponse!![i].option!![0]");
                    radioButton50.setText(convertHtmlToString(str15));
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding147 = get_binding();
                RadioButton radioButton51 = fragmentTeacherSurveyQuestionsBinding147 != null ? fragmentTeacherSurveyQuestionsBinding147.option2 : null;
                if (radioButton51 == null) {
                    return;
                }
                ArrayList<SurveyQuestion> arrayList46 = this.surveyResponse;
                Intrinsics.checkNotNull(arrayList46);
                ArrayList<String> option21 = arrayList46.get(this.i).getOption();
                Intrinsics.checkNotNull(option21);
                String str16 = option21.get(1);
                Intrinsics.checkNotNullExpressionValue(str16, "surveyResponse!![i].option!![1]");
                radioButton51.setText(convertHtmlToString(str16));
                return;
            }
            ArrayList<SurveyQuestion> arrayList47 = this.surveyResponse;
            Intrinsics.checkNotNull(arrayList47);
            ArrayList<String> option22 = arrayList47.get(this.i).getOption();
            Intrinsics.checkNotNull(option22);
            if (option22.size() == 3) {
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding148 = get_binding();
                RadioButton radioButton52 = fragmentTeacherSurveyQuestionsBinding148 != null ? fragmentTeacherSurveyQuestionsBinding148.option1 : null;
                if (radioButton52 != null) {
                    radioButton52.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding149 = get_binding();
                RadioButton radioButton53 = fragmentTeacherSurveyQuestionsBinding149 != null ? fragmentTeacherSurveyQuestionsBinding149.option2 : null;
                if (radioButton53 != null) {
                    radioButton53.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding150 = get_binding();
                RadioButton radioButton54 = fragmentTeacherSurveyQuestionsBinding150 != null ? fragmentTeacherSurveyQuestionsBinding150.option3 : null;
                if (radioButton54 != null) {
                    radioButton54.setVisibility(0);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding151 = get_binding();
                RadioButton radioButton55 = fragmentTeacherSurveyQuestionsBinding151 != null ? fragmentTeacherSurveyQuestionsBinding151.option4 : null;
                if (radioButton55 != null) {
                    radioButton55.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding152 = get_binding();
                RadioButton radioButton56 = fragmentTeacherSurveyQuestionsBinding152 != null ? fragmentTeacherSurveyQuestionsBinding152.option5 : null;
                if (radioButton56 != null) {
                    radioButton56.setVisibility(8);
                }
                FragmentTeacherSurveyQuestionsBinding fragmentTeacherSurveyQuestionsBinding153 = get_binding();
                RadioButton radioButton57 = fragmentTeacherSurveyQuestionsBinding153 != null ? fragmentTeacherSurveyQuestionsBinding153.option1 : null;
                if (radioButton57 != null) {
                    ArrayList<SurveyQuestion> arrayList48 = this.surveyResponse;
                    Intrinsics.checkNotNull(arrayList48);
                    ArrayList<String> option23 = arrayList48.get(this.i).getOption();
                    Intrinsics.checkNotNull(option23);
                    String str17 = option23.get(0);
                    Intrinsics.checkNotNullExpressionValue(str17, 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x120b: INVOKE (r4v98 'str17' java.lang.String), (r4v7 ?? I:java.lang.String) STATIC call: kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(java.lang.Object, java.lang.String):void A[MD:(java.lang.Object, java.lang.String):void (m)] in method: in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionFragment.doTheSurvey(java.lang.String, int):void, file: classes5.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v7 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 5653
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: in.etuwa.app.ui.survey.teachersurvey.coursesurveyquestions.CourseSurveyQuestionFragment.doTheSurvey(java.lang.String, int):void");
                }
            }