package com.stripe.android.networking;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import com.onesignal.session.internal.outcomes.impl.OutcomeConstants;
import com.stripe.android.ApiVersion;
import com.stripe.android.AppInfo;
import com.stripe.android.DefaultFraudDetectionDataRepository;
import com.stripe.android.FraudDetectionDataRepository;
import com.stripe.android.Stripe;
import com.stripe.android.StripeApiBeta;
import com.stripe.android.cards.Bin;
import com.stripe.android.core.Logger;
import com.stripe.android.core.StripeError;
import com.stripe.android.core.exception.APIConnectionException;
import com.stripe.android.core.exception.APIException;
import com.stripe.android.core.exception.InvalidRequestException;
import com.stripe.android.core.exception.StripeException;
import com.stripe.android.core.injection.IOContext;
import com.stripe.android.core.model.StripeModel;
import com.stripe.android.core.networking.AnalyticsRequest;
import com.stripe.android.core.networking.AnalyticsRequestExecutor;
import com.stripe.android.core.networking.DefaultAnalyticsRequestExecutor;
import com.stripe.android.core.networking.DefaultStripeNetworkClient;
import com.stripe.android.core.networking.RequestId;
import com.stripe.android.core.networking.StripeNetworkClient;
import com.stripe.android.core.networking.StripeResponse;
import com.stripe.android.core.networking.StripeResponseKtxKt;
import com.stripe.android.exception.AuthenticationException;
import com.stripe.android.exception.CardException;
import com.stripe.android.exception.PermissionException;
import com.stripe.android.exception.RateLimitException;
import com.stripe.android.model.BankStatuses;
import com.stripe.android.model.CardMetadata;
import com.stripe.android.model.ConfirmPaymentIntentParams;
import com.stripe.android.model.ConfirmSetupIntentParams;
import com.stripe.android.model.ConsumerSessionLookup;
import com.stripe.android.model.Customer;
import com.stripe.android.model.IssuingCardPin;
import com.stripe.android.model.ListPaymentMethodsParams;
import com.stripe.android.model.PaymentIntent;
import com.stripe.android.model.PaymentMethod;
import com.stripe.android.model.PaymentMethodCreateParams;
import com.stripe.android.model.PaymentMethodsList;
import com.stripe.android.model.RadarSession;
import com.stripe.android.model.SetupIntent;
import com.stripe.android.model.ShippingInformation;
import com.stripe.android.model.Source;
import com.stripe.android.model.SourceParams;
import com.stripe.android.model.Stripe3ds2AuthParams;
import com.stripe.android.model.Stripe3ds2AuthResult;
import com.stripe.android.model.StripeErrorJsonParser;
import com.stripe.android.model.StripeFile;
import com.stripe.android.model.StripeFileParams;
import com.stripe.android.model.StripeIntent;
import com.stripe.android.model.Token;
import com.stripe.android.model.TokenParams;
import com.stripe.android.model.parsers.CardMetadataJsonParser;
import com.stripe.android.model.parsers.ConsumerSessionLookupJsonParser;
import com.stripe.android.model.parsers.CustomerJsonParser;
import com.stripe.android.model.parsers.FpxBankStatusesJsonParser;
import com.stripe.android.model.parsers.IssuingCardPinJsonParser;
import com.stripe.android.model.parsers.ModelJsonParser;
import com.stripe.android.model.parsers.PaymentIntentJsonParser;
import com.stripe.android.model.parsers.PaymentMethodJsonParser;
import com.stripe.android.model.parsers.PaymentMethodPreferenceForPaymentIntentJsonParser;
import com.stripe.android.model.parsers.PaymentMethodPreferenceForSetupIntentJsonParser;
import com.stripe.android.model.parsers.PaymentMethodPreferenceJsonParser;
import com.stripe.android.model.parsers.PaymentMethodsListJsonParser;
import com.stripe.android.model.parsers.RadarSessionJsonParser;
import com.stripe.android.model.parsers.SetupIntentJsonParser;
import com.stripe.android.model.parsers.SourceJsonParser;
import com.stripe.android.model.parsers.Stripe3ds2AuthResultJsonParser;
import com.stripe.android.model.parsers.StripeFileJsonParser;
import com.stripe.android.model.parsers.TokenJsonParser;
import com.stripe.android.networking.ApiRequest;
import com.stripe.android.payments.core.injection.NamedConstantsKt;
import com.stripe.android.utils.StripeUrlUtils;
import java.io.IOException;
import java.security.Security;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: StripeApiRepository.kt */
@Metadata(d1 = {"\u0000\u009c\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 Ý\u00012\u00020\u0001:\u0004Ý\u0001Þ\u0001BQ\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011B£\u0001\b\u0001\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\n\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0006¢\u0006\u0002\u0010\u001fJK\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0004\b.\u0010/JA\u00100\u001a\u0004\u0018\u0001012\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u00102\u001a\u00020\u00062\u0006\u0010,\u001a\u00020-H\u0096@ø\u0001\u0000¢\u0006\u0002\u00103J$\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006052\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0002J-\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\u0006\u0010:\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0004\b;\u0010<J-\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010?\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\u0006\u0010:\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0004\b@\u0010<J%\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010,\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0004\bC\u0010DJ3\u0010E\u001a\u0004\u0018\u0001082\u0006\u0010F\u001a\u00020G2\u0006\u0010:\u001a\u00020-2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0090@ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJ1\u0010L\u001a\u0004\u0018\u0001082\u0006\u0010F\u001a\u00020G2\u0006\u0010:\u001a\u00020-2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010KJ3\u0010M\u001a\u0004\u0018\u00010>2\u0006\u0010N\u001a\u00020O2\u0006\u0010:\u001a\u00020-2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0090@ø\u0001\u0000¢\u0006\u0004\bP\u0010QJ*\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020T0S2\u0006\u0010U\u001a\u00020\u00062\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0002J#\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010,\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0004\bZ\u0010[J#\u0010\\\u001a\u0004\u0018\u0001012\u0006\u0010]\u001a\u00020^2\u0006\u0010:\u001a\u00020-H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010_J\u001d\u0010`\u001a\u0004\u0018\u00010a2\u0006\u0010,\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0004\bb\u0010cJ%\u0010d\u001a\u0004\u0018\u00010'2\u0006\u0010e\u001a\u00020f2\u0006\u0010:\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0004\bg\u0010hJ%\u0010i\u001a\u0004\u0018\u00010j2\u0006\u0010k\u001a\u00020l2\u0006\u0010:\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0004\bm\u0010nJC\u0010o\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010,\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0004\bp\u00103J9\u0010q\u001a\u0004\u0018\u0001012\u0006\u0010)\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u00102\u001a\u00020\u00062\u0006\u0010,\u001a\u00020-H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010rJ\b\u0010s\u001a\u00020tH\u0002JA\u0010u\u001a\u0004\u0018\u0001Hv\"\b\b\u0000\u0010v*\u00020w2\u0006\u0010x\u001a\u00020y2\f\u0010z\u001a\b\u0012\u0004\u0012\u0002Hv0{2\f\u0010|\u001a\b\u0012\u0004\u0012\u00020}0\u0005H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010~J\u0018\u0010\u007f\u001a\u00020}2\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0001¢\u0006\u0003\b\u0082\u0001J\u0012\u0010\u007f\u001a\u00020}2\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0002J\t\u0010\u0085\u0001\u001a\u00020}H\u0002J+\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u00012\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\u0006\u0010:\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0017\u0010\u008c\u0001\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0006H\u0001¢\u0006\u0003\b\u008d\u0001J\u001e\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0006\u0010:\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0005\b\u0090\u0001\u0010cJA\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u0002010I2\b\u0010\u0092\u0001\u001a\u00030\u0093\u00012\u0006\u0010)\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010,\u001a\u00020-H\u0096@ø\u0001\u0000¢\u0006\u0003\u0010\u0094\u0001J\u0019\u0010\u0095\u0001\u001a\u00020}2\u000e\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0097\u0001H\u0002J&\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0099\u00012\u0007\u0010\u009a\u0001\u001a\u00020\u00062\u0006\u0010,\u001a\u00020-H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010DJ3\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0097\u00012\u0006\u0010x\u001a\u00020y2\f\u0010|\u001a\b\u0012\u0004\u0012\u00020}0\u0005H\u0081@ø\u0001\u0000¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J?\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0097\u00012\b\u0010\u009f\u0001\u001a\u00030 \u00012\u0016\u0010|\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010¢\u0001\u0012\u0004\u0012\u00020}0¡\u0001H\u0081@ø\u0001\u0000¢\u0006\u0006\b£\u0001\u0010¤\u0001J@\u0010¥\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020T0S2\u0013\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020T0S2\b\u0010]\u001a\u0004\u0018\u00010^2\n\b\u0002\u0010e\u001a\u0004\u0018\u00010fH\u0002J'\u0010¦\u0001\u001a\u0004\u0018\u0001082\u0006\u0010U\u001a\u00020\u00062\u0006\u0010:\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0005\b§\u0001\u0010DJ\u0012\u0010¨\u0001\u001a\u00020}2\u0007\u0010©\u0001\u001a\u00020tH\u0002J7\u0010ª\u0001\u001a\u0005\u0018\u00010«\u00012\u0006\u0010(\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010,\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J;\u0010®\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010¯\u0001\u001a\u00020\u00062\u0007\u0010°\u0001\u001a\u00020\u00062\u0007\u0010±\u0001\u001a\u00020\u00062\u0006\u0010,\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0006\b²\u0001\u0010³\u0001J'\u0010´\u0001\u001a\u00030µ\u00012\u0007\u0010¶\u0001\u001a\u00020\u00062\u0006\u0010,\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0005\b·\u0001\u0010DJ3\u0010¸\u0001\u001a\u0004\u0018\u0001082\u0006\u0010U\u001a\u00020\u00062\u0006\u0010:\u001a\u00020-2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0096@ø\u0001\u0000¢\u0006\u0003\u0010¹\u0001J/\u0010º\u0001\u001a\u0004\u0018\u0001082\u0006\u0010U\u001a\u00020\u00062\u0006\u0010:\u001a\u00020-2\b\u0010»\u0001\u001a\u00030¼\u0001H\u0096@ø\u0001\u0000¢\u0006\u0003\u0010½\u0001J3\u0010¾\u0001\u001a\u0004\u0018\u00010>2\u0006\u0010U\u001a\u00020\u00062\u0006\u0010:\u001a\u00020-2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0096@ø\u0001\u0000¢\u0006\u0003\u0010¹\u0001J/\u0010¿\u0001\u001a\u0004\u0018\u00010>2\u0006\u0010U\u001a\u00020\u00062\u0006\u0010:\u001a\u00020-2\b\u0010»\u0001\u001a\u00030¼\u0001H\u0096@ø\u0001\u0000¢\u0006\u0003\u0010½\u0001J/\u0010À\u0001\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u00062\u0006\u0010:\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0005\bÁ\u0001\u0010<J5\u0010Â\u0001\u001a\u00030Ã\u00012\u0006\u0010U\u001a\u00020\u00062\u0006\u0010:\u001a\u00020-2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0090@ø\u0001\u0000¢\u0006\u0006\bÄ\u0001\u0010¹\u0001JW\u0010Å\u0001\u001a\u0005\u0018\u0001HÆ\u0001\"\n\b\u0000\u0010Æ\u0001*\u00030Ã\u00012\u0006\u0010U\u001a\u00020\u00062\u0006\u0010:\u001a\u00020-2\b\u0010»\u0001\u001a\u00030¼\u00012\u000f\u0010Ç\u0001\u001a\n\u0012\u0005\u0012\u0003HÆ\u00010È\u00012\b\u0010É\u0001\u001a\u00030\u0084\u0001H\u0082@ø\u0001\u0000¢\u0006\u0003\u0010Ê\u0001JI\u0010Ë\u0001\u001a\u0005\u0018\u00010«\u00012\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\b\u0010Ì\u0001\u001a\u00030Í\u00012\u0006\u0010,\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001JN\u0010Ð\u0001\u001a\u0005\u0018\u00010«\u00012\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0005\bÑ\u0001\u0010/J*\u0010Ò\u0001\u001a\u0004\u0018\u00010B2\b\u0010Ó\u0001\u001a\u00030Ô\u00012\u0006\u0010,\u001a\u00020-H\u0091@ø\u0001\u0000¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001JB\u0010×\u0001\u001a\u00020}2\u0007\u0010¯\u0001\u001a\u00020\u00062\u0007\u0010Ø\u0001\u001a\u00020\u00062\u0007\u0010°\u0001\u001a\u00020\u00062\u0007\u0010±\u0001\u001a\u00020\u00062\u0006\u0010,\u001a\u00020-H\u0090@ø\u0001\u0000¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u001f\u0010Û\u0001\u001a\u00020G*\u00020G2\u0006\u0010:\u001a\u00020-H\u0082@ø\u0001\u0000¢\u0006\u0003\u0010Ü\u0001R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\u0004\u0018\u00010#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006ß\u0001"}, d2 = {"Lcom/stripe/android/networking/StripeApiRepository;", "Lcom/stripe/android/networking/StripeRepository;", "appContext", "Landroid/content/Context;", "publishableKeyProvider", "Lkotlin/Function0;", "", "workContext", "Lkotlin/coroutines/CoroutineContext;", "productUsageTokens", "", "paymentAnalyticsRequestFactory", "Lcom/stripe/android/networking/PaymentAnalyticsRequestFactory;", "analyticsRequestExecutor", "Lcom/stripe/android/core/networking/AnalyticsRequestExecutor;", "logger", "Lcom/stripe/android/core/Logger;", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/CoroutineContext;Ljava/util/Set;Lcom/stripe/android/networking/PaymentAnalyticsRequestFactory;Lcom/stripe/android/core/networking/AnalyticsRequestExecutor;Lcom/stripe/android/core/Logger;)V", "context", "appInfo", "Lcom/stripe/android/AppInfo;", "stripeNetworkClient", "Lcom/stripe/android/core/networking/StripeNetworkClient;", "fraudDetectionDataRepository", "Lcom/stripe/android/FraudDetectionDataRepository;", "fraudDetectionDataParamsUtils", "Lcom/stripe/android/networking/FraudDetectionDataParamsUtils;", "betas", "Lcom/stripe/android/StripeApiBeta;", "apiVersion", "sdkVersion", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lcom/stripe/android/AppInfo;Lcom/stripe/android/core/Logger;Lkotlin/coroutines/CoroutineContext;Ljava/util/Set;Lcom/stripe/android/core/networking/StripeNetworkClient;Lcom/stripe/android/core/networking/AnalyticsRequestExecutor;Lcom/stripe/android/FraudDetectionDataRepository;Lcom/stripe/android/networking/PaymentAnalyticsRequestFactory;Lcom/stripe/android/networking/FraudDetectionDataParamsUtils;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;)V", "apiRequestFactory", "Lcom/stripe/android/networking/ApiRequest$Factory;", "fraudDetectionData", "Lcom/stripe/android/networking/FraudDetectionData;", "getFraudDetectionData", "()Lcom/stripe/android/networking/FraudDetectionData;", "addCustomerSource", "Lcom/stripe/android/model/Source;", "customerId", NamedConstantsKt.PUBLISHABLE_KEY, "sourceId", LogWriteConstants.SOURCE_TYPE, "requestOptions", "Lcom/stripe/android/networking/ApiRequest$Options;", "addCustomerSource$payments_core_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attachPaymentMethod", "Lcom/stripe/android/model/PaymentMethod;", "paymentMethodId", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildPaymentUserAgentPair", "Lkotlin/Pair;", "attribution", "cancelPaymentIntentSource", "Lcom/stripe/android/model/PaymentIntent;", "paymentIntentId", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "cancelPaymentIntentSource$payments_core_release", "(Ljava/lang/String;Ljava/lang/String;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelSetupIntentSource", "Lcom/stripe/android/model/SetupIntent;", "setupIntentId", "cancelSetupIntentSource$payments_core_release", "complete3ds2Auth", "Lcom/stripe/android/model/Stripe3ds2AuthResult;", "complete3ds2Auth$payments_core_release", "(Ljava/lang/String;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPaymentIntent", "confirmPaymentIntentParams", "Lcom/stripe/android/model/ConfirmPaymentIntentParams;", "expandFields", "", "confirmPaymentIntent$payments_core_release", "(Lcom/stripe/android/model/ConfirmPaymentIntentParams;Lcom/stripe/android/networking/ApiRequest$Options;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPaymentIntentInternal", "confirmSetupIntent", "confirmSetupIntentParams", "Lcom/stripe/android/model/ConfirmSetupIntentParams;", "confirmSetupIntent$payments_core_release", "(Lcom/stripe/android/model/ConfirmSetupIntentParams;Lcom/stripe/android/networking/ApiRequest$Options;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createClientSecretParam", "", "", "clientSecret", "createFile", "Lcom/stripe/android/model/StripeFile;", "fileParams", "Lcom/stripe/android/model/StripeFileParams;", "createFile$payments_core_release", "(Lcom/stripe/android/model/StripeFileParams;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPaymentMethod", "paymentMethodCreateParams", "Lcom/stripe/android/model/PaymentMethodCreateParams;", "(Lcom/stripe/android/model/PaymentMethodCreateParams;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createRadarSession", "Lcom/stripe/android/model/RadarSession;", "createRadarSession$payments_core_release", "(Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSource", "sourceParams", "Lcom/stripe/android/model/SourceParams;", "createSource$payments_core_release", "(Lcom/stripe/android/model/SourceParams;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createToken", "Lcom/stripe/android/model/Token;", "tokenParams", "Lcom/stripe/android/model/TokenParams;", "createToken$payments_core_release", "(Lcom/stripe/android/model/TokenParams;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCustomerSource", "deleteCustomerSource$payments_core_release", "detachPaymentMethod", "(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disableDnsCache", "Lcom/stripe/android/networking/StripeApiRepository$DnsCacheData;", "fetchStripeModel", "ModelType", "Lcom/stripe/android/core/model/StripeModel;", "apiRequest", "Lcom/stripe/android/networking/ApiRequest;", "jsonParser", "Lcom/stripe/android/model/parsers/ModelJsonParser;", "onResponse", "", "(Lcom/stripe/android/networking/ApiRequest;Lcom/stripe/android/model/parsers/ModelJsonParser;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fireAnalyticsRequest", "params", "Lcom/stripe/android/core/networking/AnalyticsRequest;", "fireAnalyticsRequest$payments_core_release", "event", "Lcom/stripe/android/networking/PaymentAnalyticsEvent;", "fireFraudDetectionDataRequest", "getCardMetadata", "Lcom/stripe/android/model/CardMetadata;", "bin", "Lcom/stripe/android/cards/Bin;", "getCardMetadata$payments_core_release", "(Lcom/stripe/android/cards/Bin;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDetachPaymentMethodUrl", "getDetachPaymentMethodUrl$payments_core_release", "getFpxBankStatus", "Lcom/stripe/android/model/BankStatuses;", "getFpxBankStatus$payments_core_release", "getPaymentMethods", "listPaymentMethodsParams", "Lcom/stripe/android/model/ListPaymentMethodsParams;", "(Lcom/stripe/android/model/ListPaymentMethodsParams;Ljava/lang/String;Ljava/util/Set;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleApiError", "response", "Lcom/stripe/android/core/networking/StripeResponse;", "lookupConsumerSession", "Lcom/stripe/android/model/ConsumerSessionLookup;", "email", "makeApiRequest", "makeApiRequest$payments_core_release", "(Lcom/stripe/android/networking/ApiRequest;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "makeFileUploadRequest", "fileUploadRequest", "Lcom/stripe/android/networking/FileUploadRequest;", "Lkotlin/Function1;", "Lcom/stripe/android/core/networking/RequestId;", "makeFileUploadRequest$payments_core_release", "(Lcom/stripe/android/networking/FileUploadRequest;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "maybeAddPaymentUserAgent", "refreshPaymentIntent", "refreshPaymentIntent$payments_core_release", "resetDnsCache", "dnsCacheData", "retrieveCustomer", "Lcom/stripe/android/model/Customer;", "retrieveCustomer$payments_core_release", "(Ljava/lang/String;Ljava/util/Set;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveIssuingCardPin", "cardId", "verificationId", "userOneTimeCode", "retrieveIssuingCardPin$payments_core_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveObject", "Lorg/json/JSONObject;", "url", "retrieveObject$payments_core_release", "retrievePaymentIntent", "(Ljava/lang/String;Lcom/stripe/android/networking/ApiRequest$Options;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrievePaymentIntentWithOrderedPaymentMethods", "locale", "Ljava/util/Locale;", "(Ljava/lang/String;Lcom/stripe/android/networking/ApiRequest$Options;Ljava/util/Locale;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveSetupIntent", "retrieveSetupIntentWithOrderedPaymentMethods", "retrieveSource", "retrieveSource$payments_core_release", "retrieveStripeIntent", "Lcom/stripe/android/model/StripeIntent;", "retrieveStripeIntent$payments_core_release", "retrieveStripeIntentWithOrderedPaymentMethods", ExifInterface.GPS_DIRECTION_TRUE, "parser", "Lcom/stripe/android/model/parsers/PaymentMethodPreferenceJsonParser;", "analyticsEvent", "(Ljava/lang/String;Lcom/stripe/android/networking/ApiRequest$Options;Ljava/util/Locale;Lcom/stripe/android/model/parsers/PaymentMethodPreferenceJsonParser;Lcom/stripe/android/networking/PaymentAnalyticsEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setCustomerShippingInfo", "shippingInformation", "Lcom/stripe/android/model/ShippingInformation;", "setCustomerShippingInfo$payments_core_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/stripe/android/model/ShippingInformation;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setDefaultCustomerSource", "setDefaultCustomerSource$payments_core_release", "start3ds2Auth", "authParams", "Lcom/stripe/android/model/Stripe3ds2AuthParams;", "start3ds2Auth$payments_core_release", "(Lcom/stripe/android/model/Stripe3ds2AuthParams;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateIssuingCardPin", "newPin", "updateIssuingCardPin$payments_core_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "maybeForDashboard", "(Lcom/stripe/android/model/ConfirmPaymentIntentParams;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "DnsCacheData", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StripeApiRepository extends StripeRepository {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DNS_CACHE_TTL_PROPERTY_NAME = "networkaddress.cache.ttl";
    private static final String PAYMENT_USER_AGENT = "payment_user_agent";
    private final AnalyticsRequestExecutor analyticsRequestExecutor;
    private final ApiRequest.Factory apiRequestFactory;
    private final AppInfo appInfo;
    private final FraudDetectionDataParamsUtils fraudDetectionDataParamsUtils;
    private final FraudDetectionDataRepository fraudDetectionDataRepository;
    private final Logger logger;
    private final PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
    private final Set<String> productUsageTokens;
    private final StripeNetworkClient stripeNetworkClient;
    private final CoroutineContext workContext;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StripeApiRepository(Context context, Function0<String> publishableKeyProvider) {
        this(context, publishableKeyProvider, null, null, null, null, null, null, null, null, null, null, null, null, 16380, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StripeApiRepository(Context context, Function0<String> publishableKeyProvider, AppInfo appInfo) {
        this(context, publishableKeyProvider, appInfo, null, null, null, null, null, null, null, null, null, null, null, 16376, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StripeApiRepository(Context context, Function0<String> publishableKeyProvider, AppInfo appInfo, Logger logger) {
        this(context, publishableKeyProvider, appInfo, logger, null, null, null, null, null, null, null, null, null, null, 16368, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StripeApiRepository(Context context, Function0<String> publishableKeyProvider, AppInfo appInfo, Logger logger, CoroutineContext workContext) {
        this(context, publishableKeyProvider, appInfo, logger, workContext, null, null, null, null, null, null, null, null, null, 16352, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StripeApiRepository(Context context, Function0<String> publishableKeyProvider, AppInfo appInfo, Logger logger, CoroutineContext workContext, Set<String> productUsageTokens) {
        this(context, publishableKeyProvider, appInfo, logger, workContext, productUsageTokens, null, null, null, null, null, null, null, null, 16320, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        Intrinsics.checkNotNullParameter(productUsageTokens, "productUsageTokens");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StripeApiRepository(Context context, Function0<String> publishableKeyProvider, AppInfo appInfo, Logger logger, CoroutineContext workContext, Set<String> productUsageTokens, StripeNetworkClient stripeNetworkClient) {
        this(context, publishableKeyProvider, appInfo, logger, workContext, productUsageTokens, stripeNetworkClient, null, null, null, null, null, null, null, 16256, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        Intrinsics.checkNotNullParameter(productUsageTokens, "productUsageTokens");
        Intrinsics.checkNotNullParameter(stripeNetworkClient, "stripeNetworkClient");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StripeApiRepository(Context context, Function0<String> publishableKeyProvider, AppInfo appInfo, Logger logger, CoroutineContext workContext, Set<String> productUsageTokens, StripeNetworkClient stripeNetworkClient, AnalyticsRequestExecutor analyticsRequestExecutor) {
        this(context, publishableKeyProvider, appInfo, logger, workContext, productUsageTokens, stripeNetworkClient, analyticsRequestExecutor, null, null, null, null, null, null, 16128, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        Intrinsics.checkNotNullParameter(productUsageTokens, "productUsageTokens");
        Intrinsics.checkNotNullParameter(stripeNetworkClient, "stripeNetworkClient");
        Intrinsics.checkNotNullParameter(analyticsRequestExecutor, "analyticsRequestExecutor");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StripeApiRepository(Context context, Function0<String> publishableKeyProvider, AppInfo appInfo, Logger logger, CoroutineContext workContext, Set<String> productUsageTokens, StripeNetworkClient stripeNetworkClient, AnalyticsRequestExecutor analyticsRequestExecutor, FraudDetectionDataRepository fraudDetectionDataRepository) {
        this(context, publishableKeyProvider, appInfo, logger, workContext, productUsageTokens, stripeNetworkClient, analyticsRequestExecutor, fraudDetectionDataRepository, null, null, null, null, null, 15872, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        Intrinsics.checkNotNullParameter(productUsageTokens, "productUsageTokens");
        Intrinsics.checkNotNullParameter(stripeNetworkClient, "stripeNetworkClient");
        Intrinsics.checkNotNullParameter(analyticsRequestExecutor, "analyticsRequestExecutor");
        Intrinsics.checkNotNullParameter(fraudDetectionDataRepository, "fraudDetectionDataRepository");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StripeApiRepository(Context context, Function0<String> publishableKeyProvider, AppInfo appInfo, Logger logger, CoroutineContext workContext, Set<String> productUsageTokens, StripeNetworkClient stripeNetworkClient, AnalyticsRequestExecutor analyticsRequestExecutor, FraudDetectionDataRepository fraudDetectionDataRepository, PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory) {
        this(context, publishableKeyProvider, appInfo, logger, workContext, productUsageTokens, stripeNetworkClient, analyticsRequestExecutor, fraudDetectionDataRepository, paymentAnalyticsRequestFactory, null, null, null, null, 15360, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        Intrinsics.checkNotNullParameter(productUsageTokens, "productUsageTokens");
        Intrinsics.checkNotNullParameter(stripeNetworkClient, "stripeNetworkClient");
        Intrinsics.checkNotNullParameter(analyticsRequestExecutor, "analyticsRequestExecutor");
        Intrinsics.checkNotNullParameter(fraudDetectionDataRepository, "fraudDetectionDataRepository");
        Intrinsics.checkNotNullParameter(paymentAnalyticsRequestFactory, "paymentAnalyticsRequestFactory");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StripeApiRepository(Context context, Function0<String> publishableKeyProvider, AppInfo appInfo, Logger logger, CoroutineContext workContext, Set<String> productUsageTokens, StripeNetworkClient stripeNetworkClient, AnalyticsRequestExecutor analyticsRequestExecutor, FraudDetectionDataRepository fraudDetectionDataRepository, PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory, FraudDetectionDataParamsUtils fraudDetectionDataParamsUtils) {
        this(context, publishableKeyProvider, appInfo, logger, workContext, productUsageTokens, stripeNetworkClient, analyticsRequestExecutor, fraudDetectionDataRepository, paymentAnalyticsRequestFactory, fraudDetectionDataParamsUtils, null, null, null, 14336, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        Intrinsics.checkNotNullParameter(productUsageTokens, "productUsageTokens");
        Intrinsics.checkNotNullParameter(stripeNetworkClient, "stripeNetworkClient");
        Intrinsics.checkNotNullParameter(analyticsRequestExecutor, "analyticsRequestExecutor");
        Intrinsics.checkNotNullParameter(fraudDetectionDataRepository, "fraudDetectionDataRepository");
        Intrinsics.checkNotNullParameter(paymentAnalyticsRequestFactory, "paymentAnalyticsRequestFactory");
        Intrinsics.checkNotNullParameter(fraudDetectionDataParamsUtils, "fraudDetectionDataParamsUtils");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StripeApiRepository(Context context, Function0<String> publishableKeyProvider, AppInfo appInfo, Logger logger, CoroutineContext workContext, Set<String> productUsageTokens, StripeNetworkClient stripeNetworkClient, AnalyticsRequestExecutor analyticsRequestExecutor, FraudDetectionDataRepository fraudDetectionDataRepository, PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory, FraudDetectionDataParamsUtils fraudDetectionDataParamsUtils, Set<? extends StripeApiBeta> betas) {
        this(context, publishableKeyProvider, appInfo, logger, workContext, productUsageTokens, stripeNetworkClient, analyticsRequestExecutor, fraudDetectionDataRepository, paymentAnalyticsRequestFactory, fraudDetectionDataParamsUtils, betas, null, null, 12288, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        Intrinsics.checkNotNullParameter(productUsageTokens, "productUsageTokens");
        Intrinsics.checkNotNullParameter(stripeNetworkClient, "stripeNetworkClient");
        Intrinsics.checkNotNullParameter(analyticsRequestExecutor, "analyticsRequestExecutor");
        Intrinsics.checkNotNullParameter(fraudDetectionDataRepository, "fraudDetectionDataRepository");
        Intrinsics.checkNotNullParameter(paymentAnalyticsRequestFactory, "paymentAnalyticsRequestFactory");
        Intrinsics.checkNotNullParameter(fraudDetectionDataParamsUtils, "fraudDetectionDataParamsUtils");
        Intrinsics.checkNotNullParameter(betas, "betas");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StripeApiRepository(Context context, Function0<String> publishableKeyProvider, AppInfo appInfo, Logger logger, CoroutineContext workContext, Set<String> productUsageTokens, StripeNetworkClient stripeNetworkClient, AnalyticsRequestExecutor analyticsRequestExecutor, FraudDetectionDataRepository fraudDetectionDataRepository, PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory, FraudDetectionDataParamsUtils fraudDetectionDataParamsUtils, Set<? extends StripeApiBeta> betas, String apiVersion) {
        this(context, publishableKeyProvider, appInfo, logger, workContext, productUsageTokens, stripeNetworkClient, analyticsRequestExecutor, fraudDetectionDataRepository, paymentAnalyticsRequestFactory, fraudDetectionDataParamsUtils, betas, apiVersion, null, 8192, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        Intrinsics.checkNotNullParameter(productUsageTokens, "productUsageTokens");
        Intrinsics.checkNotNullParameter(stripeNetworkClient, "stripeNetworkClient");
        Intrinsics.checkNotNullParameter(analyticsRequestExecutor, "analyticsRequestExecutor");
        Intrinsics.checkNotNullParameter(fraudDetectionDataRepository, "fraudDetectionDataRepository");
        Intrinsics.checkNotNullParameter(paymentAnalyticsRequestFactory, "paymentAnalyticsRequestFactory");
        Intrinsics.checkNotNullParameter(fraudDetectionDataParamsUtils, "fraudDetectionDataParamsUtils");
        Intrinsics.checkNotNullParameter(betas, "betas");
        Intrinsics.checkNotNullParameter(apiVersion, "apiVersion");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ StripeApiRepository(Context context, Function0 function0, AppInfo appInfo, Logger logger, CoroutineContext coroutineContext, Set set, StripeNetworkClient stripeNetworkClient, AnalyticsRequestExecutor analyticsRequestExecutor, FraudDetectionDataRepository fraudDetectionDataRepository, PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory, FraudDetectionDataParamsUtils fraudDetectionDataParamsUtils, Set set2, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function0, r3, r12, r13, r14, r7, r8, r9, r10, r11, r15, (i & 4096) != 0 ? new ApiVersion(r15).getCode() : str, (i & 8192) != 0 ? Stripe.VERSION : str2);
        StripeNetworkClient stripeNetworkClient2;
        AppInfo appInfo2 = (i & 4) != 0 ? Stripe.INSTANCE.getAppInfo() : appInfo;
        Logger noop = (i & 8) != 0 ? Logger.INSTANCE.noop() : logger;
        CoroutineContext io2 = (i & 16) != 0 ? Dispatchers.getIO() : coroutineContext;
        Set emptySet = (i & 32) != 0 ? SetsKt.emptySet() : set;
        if ((i & 64) != 0) {
            stripeNetworkClient2 = new DefaultStripeNetworkClient(io2, null, null, 0, noop, 14, null);
        } else {
            stripeNetworkClient2 = stripeNetworkClient;
        }
        AnalyticsRequestExecutor defaultAnalyticsRequestExecutor = (i & 128) != 0 ? new DefaultAnalyticsRequestExecutor(noop, io2) : analyticsRequestExecutor;
        FraudDetectionDataRepository defaultFraudDetectionDataRepository = (i & 256) != 0 ? new DefaultFraudDetectionDataRepository(context, io2) : fraudDetectionDataRepository;
        PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory2 = (i & 512) != 0 ? new PaymentAnalyticsRequestFactory(context, (Function0<String>) function0, (Set<String>) emptySet) : paymentAnalyticsRequestFactory;
        FraudDetectionDataParamsUtils fraudDetectionDataParamsUtils2 = (i & 1024) != 0 ? new FraudDetectionDataParamsUtils() : fraudDetectionDataParamsUtils;
        Set emptySet2 = (i & 2048) != 0 ? SetsKt.emptySet() : set2;
    }

    public StripeApiRepository(Context context, Function0<String> publishableKeyProvider, AppInfo appInfo, Logger logger, CoroutineContext workContext, Set<String> productUsageTokens, StripeNetworkClient stripeNetworkClient, AnalyticsRequestExecutor analyticsRequestExecutor, FraudDetectionDataRepository fraudDetectionDataRepository, PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory, FraudDetectionDataParamsUtils fraudDetectionDataParamsUtils, Set<? extends StripeApiBeta> betas, String apiVersion, String sdkVersion) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        Intrinsics.checkNotNullParameter(productUsageTokens, "productUsageTokens");
        Intrinsics.checkNotNullParameter(stripeNetworkClient, "stripeNetworkClient");
        Intrinsics.checkNotNullParameter(analyticsRequestExecutor, "analyticsRequestExecutor");
        Intrinsics.checkNotNullParameter(fraudDetectionDataRepository, "fraudDetectionDataRepository");
        Intrinsics.checkNotNullParameter(paymentAnalyticsRequestFactory, "paymentAnalyticsRequestFactory");
        Intrinsics.checkNotNullParameter(fraudDetectionDataParamsUtils, "fraudDetectionDataParamsUtils");
        Intrinsics.checkNotNullParameter(betas, "betas");
        Intrinsics.checkNotNullParameter(apiVersion, "apiVersion");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        this.appInfo = appInfo;
        this.logger = logger;
        this.workContext = workContext;
        this.productUsageTokens = productUsageTokens;
        this.stripeNetworkClient = stripeNetworkClient;
        this.analyticsRequestExecutor = analyticsRequestExecutor;
        this.fraudDetectionDataRepository = fraudDetectionDataRepository;
        this.paymentAnalyticsRequestFactory = paymentAnalyticsRequestFactory;
        this.fraudDetectionDataParamsUtils = fraudDetectionDataParamsUtils;
        this.apiRequestFactory = new ApiRequest.Factory(appInfo, apiVersion, sdkVersion);
        fireFraudDetectionDataRequest();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Inject
    public StripeApiRepository(Context appContext, @Named("publishableKey") Function0<String> publishableKeyProvider, @IOContext CoroutineContext workContext, @Named("productUsage") Set<String> productUsageTokens, PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory, AnalyticsRequestExecutor analyticsRequestExecutor, Logger logger) {
        this(appContext, publishableKeyProvider, null, logger, workContext, productUsageTokens, null, analyticsRequestExecutor, null, paymentAnalyticsRequestFactory, null, null, null, null, 15684, null);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        Intrinsics.checkNotNullParameter(productUsageTokens, "productUsageTokens");
        Intrinsics.checkNotNullParameter(paymentAnalyticsRequestFactory, "paymentAnalyticsRequestFactory");
        Intrinsics.checkNotNullParameter(analyticsRequestExecutor, "analyticsRequestExecutor");
        Intrinsics.checkNotNullParameter(logger, "logger");
    }

    private final FraudDetectionData getFraudDetectionData() {
        return this.fraudDetectionDataRepository.getCached();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.stripe.android.networking.StripeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object retrieveStripeIntent$payments_core_release(String str, ApiRequest.Options options, List<String> list, Continuation<? super StripeIntent> continuation) {
        StripeApiRepository$retrieveStripeIntent$1 stripeApiRepository$retrieveStripeIntent$1;
        int i;
        if (continuation instanceof StripeApiRepository$retrieveStripeIntent$1) {
            stripeApiRepository$retrieveStripeIntent$1 = (StripeApiRepository$retrieveStripeIntent$1) continuation;
            if ((stripeApiRepository$retrieveStripeIntent$1.label & Integer.MIN_VALUE) != 0) {
                stripeApiRepository$retrieveStripeIntent$1.label -= Integer.MIN_VALUE;
                Object obj = stripeApiRepository$retrieveStripeIntent$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeApiRepository$retrieveStripeIntent$1.label;
                if (i == 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (StripeIntent) obj;
                        }
                        throw new IllegalArgumentException("Could not retrieve PaymentIntent.".toString());
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (obj == null) {
                        return (StripeIntent) obj;
                    }
                    throw new IllegalArgumentException("Could not retrieve SetupIntent.".toString());
                }
                ResultKt.throwOnFailure(obj);
                if (PaymentIntent.ClientSecret.INSTANCE.isMatch(str)) {
                    stripeApiRepository$retrieveStripeIntent$1.label = 1;
                    obj = retrievePaymentIntent(str, options, list, stripeApiRepository$retrieveStripeIntent$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (obj == null) {
                    }
                } else if (SetupIntent.ClientSecret.INSTANCE.isMatch(str)) {
                    stripeApiRepository$retrieveStripeIntent$1.label = 2;
                    obj = retrieveSetupIntent(str, options, list, stripeApiRepository$retrieveStripeIntent$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (obj == null) {
                    }
                } else {
                    throw new IllegalStateException("Invalid client secret.".toString());
                }
            }
        }
        stripeApiRepository$retrieveStripeIntent$1 = new StripeApiRepository$retrieveStripeIntent$1(this, continuation);
        Object obj2 = stripeApiRepository$retrieveStripeIntent$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeApiRepository$retrieveStripeIntent$1.label;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006b A[PHI: r9
      0x006b: PHI (r9v6 java.lang.Object) = (r9v5 java.lang.Object), (r9v1 java.lang.Object) binds: [B:17:0x0068, B:10:0x0029] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.stripe.android.networking.StripeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object confirmPaymentIntent$payments_core_release(ConfirmPaymentIntentParams confirmPaymentIntentParams, ApiRequest.Options options, List<String> list, Continuation<? super PaymentIntent> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeApiRepository$confirmPaymentIntent$1 stripeApiRepository$confirmPaymentIntent$1;
        int i;
        StripeApiRepository stripeApiRepository;
        if (continuation instanceof StripeApiRepository$confirmPaymentIntent$1) {
            stripeApiRepository$confirmPaymentIntent$1 = (StripeApiRepository$confirmPaymentIntent$1) continuation;
            if ((stripeApiRepository$confirmPaymentIntent$1.label & Integer.MIN_VALUE) != 0) {
                stripeApiRepository$confirmPaymentIntent$1.label -= Integer.MIN_VALUE;
                Object obj = stripeApiRepository$confirmPaymentIntent$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeApiRepository$confirmPaymentIntent$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    stripeApiRepository$confirmPaymentIntent$1.L$0 = options;
                    stripeApiRepository$confirmPaymentIntent$1.L$1 = list;
                    stripeApiRepository$confirmPaymentIntent$1.L$2 = this;
                    stripeApiRepository$confirmPaymentIntent$1.label = 1;
                    obj = maybeForDashboard(confirmPaymentIntentParams, options, stripeApiRepository$confirmPaymentIntent$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    stripeApiRepository = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    stripeApiRepository = (StripeApiRepository) stripeApiRepository$confirmPaymentIntent$1.L$2;
                    list = (List) stripeApiRepository$confirmPaymentIntent$1.L$1;
                    options = (ApiRequest.Options) stripeApiRepository$confirmPaymentIntent$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                stripeApiRepository$confirmPaymentIntent$1.L$0 = null;
                stripeApiRepository$confirmPaymentIntent$1.L$1 = null;
                stripeApiRepository$confirmPaymentIntent$1.L$2 = null;
                stripeApiRepository$confirmPaymentIntent$1.label = 2;
                obj = stripeApiRepository.confirmPaymentIntentInternal((ConfirmPaymentIntentParams) obj, options, list, stripeApiRepository$confirmPaymentIntent$1);
                return obj != coroutine_suspended ? coroutine_suspended : obj;
            }
        }
        stripeApiRepository$confirmPaymentIntent$1 = new StripeApiRepository$confirmPaymentIntent$1(this, continuation);
        Object obj2 = stripeApiRepository$confirmPaymentIntent$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeApiRepository$confirmPaymentIntent$1.label;
        if (i != 0) {
        }
        stripeApiRepository$confirmPaymentIntent$1.L$0 = null;
        stripeApiRepository$confirmPaymentIntent$1.L$1 = null;
        stripeApiRepository$confirmPaymentIntent$1.L$2 = null;
        stripeApiRepository$confirmPaymentIntent$1.label = 2;
        obj2 = stripeApiRepository.confirmPaymentIntentInternal((ConfirmPaymentIntentParams) obj2, options, list, stripeApiRepository$confirmPaymentIntent$1);
        if (obj2 != coroutine_suspended2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object confirmPaymentIntentInternal(final ConfirmPaymentIntentParams confirmPaymentIntentParams, ApiRequest.Options options, List<String> list, Continuation<? super PaymentIntent> continuation) {
        FraudDetectionDataParamsUtils fraudDetectionDataParamsUtils = this.fraudDetectionDataParamsUtils;
        Map<String, Object> paramMap = confirmPaymentIntentParams.toParamMap();
        if (options.getApiKeyIsUserKey$payments_core_release()) {
            paramMap = MapsKt.minus(paramMap, "client_secret");
        }
        Map<String, Object> maybeAddPaymentUserAgent = maybeAddPaymentUserAgent(paramMap, confirmPaymentIntentParams.getPaymentMethodCreateParams(), confirmPaymentIntentParams.getSourceParams());
        Companion companion = INSTANCE;
        Map<String, ?> addFraudDetectionData$payments_core_release = fraudDetectionDataParamsUtils.addFraudDetectionData$payments_core_release(MapsKt.plus(maybeAddPaymentUserAgent, companion.createExpandParam(list)), getFraudDetectionData());
        String confirmPaymentIntentUrl$payments_core_release = companion.getConfirmPaymentIntentUrl$payments_core_release(new PaymentIntent.ClientSecret(confirmPaymentIntentParams.getClientSecret()).getPaymentIntentId());
        fireFraudDetectionDataRequest();
        return fetchStripeModel(this.apiRequestFactory.createPost(confirmPaymentIntentUrl$payments_core_release, options, addFraudDetectionData$payments_core_release), new PaymentIntentJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$confirmPaymentIntentInternal$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                PaymentMethodCreateParams paymentMethodCreateParams = ConfirmPaymentIntentParams.this.getPaymentMethodCreateParams();
                String str = null;
                String typeCode = paymentMethodCreateParams == null ? null : paymentMethodCreateParams.getTypeCode();
                if (typeCode == null) {
                    SourceParams sourceParams = ConfirmPaymentIntentParams.this.getSourceParams();
                    if (sourceParams != null) {
                        str = sourceParams.getType();
                    }
                } else {
                    str = typeCode;
                }
                StripeApiRepository stripeApiRepository = this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(paymentAnalyticsRequestFactory.createPaymentIntentConfirmation$payments_core_release(str));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object retrievePaymentIntent(String str, ApiRequest.Options options, List<String> list, Continuation<? super PaymentIntent> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        Map<String, ?> createClientSecretParam;
        String paymentIntentId = new PaymentIntent.ClientSecret(str).getPaymentIntentId();
        if (!options.getApiKeyIsUserKey$payments_core_release()) {
            createClientSecretParam = createClientSecretParam(str, list);
        } else {
            createClientSecretParam = INSTANCE.createExpandParam(list);
        }
        fireFraudDetectionDataRequest();
        return fetchStripeModel(this.apiRequestFactory.createGet(INSTANCE.getRetrievePaymentIntentUrl$payments_core_release(paymentIntentId), options, createClientSecretParam), new PaymentIntentJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$retrievePaymentIntent$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.PaymentIntentRetrieve, null, null, null, null, 30, null));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object refreshPaymentIntent$payments_core_release(String str, ApiRequest.Options options, Continuation<? super PaymentIntent> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        String paymentIntentId = new PaymentIntent.ClientSecret(str).getPaymentIntentId();
        fireFraudDetectionDataRequest();
        return fetchStripeModel(this.apiRequestFactory.createPost(INSTANCE.getRefreshPaymentIntentUrl$payments_core_release(paymentIntentId), options, createClientSecretParam(str, CollectionsKt.emptyList())), new PaymentIntentJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$refreshPaymentIntent$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.PaymentIntentRefresh, null, null, null, null, 30, null));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object retrievePaymentIntentWithOrderedPaymentMethods(String str, ApiRequest.Options options, Locale locale, Continuation<? super PaymentIntent> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        return retrieveStripeIntentWithOrderedPaymentMethods(str, options, locale, new PaymentMethodPreferenceForPaymentIntentJsonParser(), PaymentAnalyticsEvent.PaymentIntentRetrieve, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object cancelPaymentIntentSource$payments_core_release(String str, String str2, ApiRequest.Options options, Continuation<? super PaymentIntent> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        fireFraudDetectionDataRequest();
        return fetchStripeModel(this.apiRequestFactory.createPost(INSTANCE.getCancelPaymentIntentSourceUrl$payments_core_release(str), options, MapsKt.mapOf(TuplesKt.to("source", str2))), new PaymentIntentJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$cancelPaymentIntentSource$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StripeApiRepository.this.fireAnalyticsRequest(PaymentAnalyticsEvent.PaymentIntentCancelSource);
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object confirmSetupIntent$payments_core_release(final ConfirmSetupIntentParams confirmSetupIntentParams, ApiRequest.Options options, List<String> list, Continuation<? super SetupIntent> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        String setupIntentId = new SetupIntent.ClientSecret(confirmSetupIntentParams.getClientSecret()).getSetupIntentId();
        fireFraudDetectionDataRequest();
        ApiRequest.Factory factory = this.apiRequestFactory;
        Companion companion = INSTANCE;
        return fetchStripeModel(factory.createPost(companion.getConfirmSetupIntentUrl$payments_core_release(setupIntentId), options, this.fraudDetectionDataParamsUtils.addFraudDetectionData$payments_core_release(MapsKt.plus(maybeAddPaymentUserAgent$default(this, confirmSetupIntentParams.toParamMap(), confirmSetupIntentParams.getPaymentMethodCreateParams$payments_core_release(), null, 4, null), companion.createExpandParam(list)), getFraudDetectionData())), new SetupIntentJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$confirmSetupIntent$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                PaymentMethodCreateParams paymentMethodCreateParams$payments_core_release = confirmSetupIntentParams.getPaymentMethodCreateParams$payments_core_release();
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(paymentAnalyticsRequestFactory.createSetupIntentConfirmation$payments_core_release(paymentMethodCreateParams$payments_core_release == null ? null : paymentMethodCreateParams$payments_core_release.getTypeCode()));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object retrieveSetupIntent(String str, ApiRequest.Options options, List<String> list, Continuation<? super SetupIntent> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        String setupIntentId = new SetupIntent.ClientSecret(str).getSetupIntentId();
        fireFraudDetectionDataRequest();
        return fetchStripeModel(this.apiRequestFactory.createGet(INSTANCE.getRetrieveSetupIntentUrl$payments_core_release(setupIntentId), options, createClientSecretParam(str, list)), new SetupIntentJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$retrieveSetupIntent$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.SetupIntentRetrieve, null, null, null, null, 30, null));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object retrieveSetupIntentWithOrderedPaymentMethods(String str, ApiRequest.Options options, Locale locale, Continuation<? super SetupIntent> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        return retrieveStripeIntentWithOrderedPaymentMethods(str, options, locale, new PaymentMethodPreferenceForSetupIntentJsonParser(), PaymentAnalyticsEvent.SetupIntentRetrieve, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object cancelSetupIntentSource$payments_core_release(String str, String str2, ApiRequest.Options options, Continuation<? super SetupIntent> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        return fetchStripeModel(this.apiRequestFactory.createPost(INSTANCE.getCancelSetupIntentSourceUrl$payments_core_release(str), options, MapsKt.mapOf(TuplesKt.to("source", str2))), new SetupIntentJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$cancelSetupIntentSource$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StripeApiRepository.this.fireAnalyticsRequest(PaymentAnalyticsEvent.SetupIntentCancelSource);
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object createSource$payments_core_release(final SourceParams sourceParams, ApiRequest.Options options, Continuation<? super Source> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        fireFraudDetectionDataRequest();
        ApiRequest.Factory factory = this.apiRequestFactory;
        String sourcesUrl$payments_core_release = INSTANCE.getSourcesUrl$payments_core_release();
        Map plus = MapsKt.plus(sourceParams.toParamMap(), buildPaymentUserAgentPair(sourceParams.getAttribution$payments_core_release()));
        FraudDetectionData fraudDetectionData = getFraudDetectionData();
        Map<String, String> params = fraudDetectionData == null ? null : fraudDetectionData.getParams();
        if (params == null) {
            params = MapsKt.emptyMap();
        }
        return fetchStripeModel(factory.createPost(sourcesUrl$payments_core_release, options, MapsKt.plus(plus, params)), new SourceJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$createSource$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(paymentAnalyticsRequestFactory.createSourceCreation$payments_core_release(sourceParams.getType(), sourceParams.getAttribution$payments_core_release()));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object retrieveSource$payments_core_release(String str, String str2, ApiRequest.Options options, Continuation<? super Source> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        return fetchStripeModel(this.apiRequestFactory.createGet(INSTANCE.getRetrieveSourceApiUrl$payments_core_release(str), options, SourceParams.INSTANCE.createRetrieveSourceParams(str2)), new SourceJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$retrieveSource$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.SourceRetrieve, null, null, null, null, 30, null));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object createPaymentMethod(final PaymentMethodCreateParams paymentMethodCreateParams, ApiRequest.Options options, Continuation<? super PaymentMethod> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        fireFraudDetectionDataRequest();
        ApiRequest.Factory factory = this.apiRequestFactory;
        String paymentMethodsUrl$payments_core_release = INSTANCE.getPaymentMethodsUrl$payments_core_release();
        Map plus = MapsKt.plus(paymentMethodCreateParams.toParamMap(), buildPaymentUserAgentPair(paymentMethodCreateParams.getAttribution$payments_core_release()));
        FraudDetectionData fraudDetectionData = getFraudDetectionData();
        Map<String, String> params = fraudDetectionData == null ? null : fraudDetectionData.getParams();
        if (params == null) {
            params = MapsKt.emptyMap();
        }
        return fetchStripeModel(factory.createPost(paymentMethodsUrl$payments_core_release, options, MapsKt.plus(plus, params)), new PaymentMethodJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$createPaymentMethod$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(paymentAnalyticsRequestFactory.createPaymentMethodCreation$payments_core_release(paymentMethodCreateParams.getType$payments_core_release(), paymentMethodCreateParams.getAttribution$payments_core_release()));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object createToken$payments_core_release(final TokenParams tokenParams, ApiRequest.Options options, Continuation<? super Token> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, CardException, APIException {
        fireFraudDetectionDataRequest();
        ApiRequest.Factory factory = this.apiRequestFactory;
        String tokensUrl$payments_core_release = INSTANCE.getTokensUrl$payments_core_release();
        Map plus = MapsKt.plus(tokenParams.toParamMap(), buildPaymentUserAgentPair(tokenParams.getAttribution$payments_core_release()));
        FraudDetectionData fraudDetectionData = getFraudDetectionData();
        Map<String, String> params = fraudDetectionData == null ? null : fraudDetectionData.getParams();
        if (params == null) {
            params = MapsKt.emptyMap();
        }
        return fetchStripeModel(factory.createPost(tokensUrl$payments_core_release, options, MapsKt.plus(plus, params)), new TokenJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$createToken$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(paymentAnalyticsRequestFactory.createTokenCreation$payments_core_release(tokenParams.getAttribution$payments_core_release(), tokenParams.getTokenType()));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object addCustomerSource$payments_core_release(String str, String str2, final Set<String> set, String str3, final String str4, ApiRequest.Options options, Continuation<? super Source> continuation) throws InvalidRequestException, APIConnectionException, APIException, AuthenticationException, CardException {
        return fetchStripeModel(this.apiRequestFactory.createPost(INSTANCE.getAddCustomerSourceUrl$payments_core_release(str), options, MapsKt.mapOf(TuplesKt.to("source", str3))), new SourceJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$addCustomerSource$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(paymentAnalyticsRequestFactory.createAddSource$payments_core_release(set, str4));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object deleteCustomerSource$payments_core_release(String str, String str2, final Set<String> set, String str3, ApiRequest.Options options, Continuation<? super Source> continuation) throws InvalidRequestException, APIConnectionException, APIException, AuthenticationException, CardException {
        return fetchStripeModel(this.apiRequestFactory.createDelete(INSTANCE.getDeleteCustomerSourceUrl$payments_core_release(str, str3), options), new SourceJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$deleteCustomerSource$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(paymentAnalyticsRequestFactory.createDeleteSource$payments_core_release(set));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object attachPaymentMethod(String str, String str2, final Set<String> set, String str3, ApiRequest.Options options, Continuation<? super PaymentMethod> continuation) throws InvalidRequestException, APIConnectionException, APIException, AuthenticationException, CardException {
        fireFraudDetectionDataRequest();
        return fetchStripeModel(this.apiRequestFactory.createPost(INSTANCE.getAttachPaymentMethodUrl$payments_core_release(str3), options, MapsKt.mapOf(TuplesKt.to("customer", str))), new PaymentMethodJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$attachPaymentMethod$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(paymentAnalyticsRequestFactory.createAttachPaymentMethod$payments_core_release(set));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object detachPaymentMethod(String str, final Set<String> set, String str2, ApiRequest.Options options, Continuation<? super PaymentMethod> continuation) throws InvalidRequestException, APIConnectionException, APIException, AuthenticationException, CardException {
        return fetchStripeModel(ApiRequest.Factory.createPost$default(this.apiRequestFactory, getDetachPaymentMethodUrl$payments_core_release(str2), options, null, 4, null), new PaymentMethodJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$detachPaymentMethod$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(paymentAnalyticsRequestFactory.createDetachPaymentMethod$payments_core_release(set));
            }
        }, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.stripe.android.networking.StripeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPaymentMethods(ListPaymentMethodsParams listPaymentMethodsParams, String str, final Set<String> set, ApiRequest.Options options, Continuation<? super List<PaymentMethod>> continuation) throws InvalidRequestException, APIConnectionException, APIException, AuthenticationException, CardException {
        StripeApiRepository$getPaymentMethods$1 stripeApiRepository$getPaymentMethods$1;
        int i;
        if (continuation instanceof StripeApiRepository$getPaymentMethods$1) {
            stripeApiRepository$getPaymentMethods$1 = (StripeApiRepository$getPaymentMethods$1) continuation;
            if ((stripeApiRepository$getPaymentMethods$1.label & Integer.MIN_VALUE) != 0) {
                stripeApiRepository$getPaymentMethods$1.label -= Integer.MIN_VALUE;
                Object obj = stripeApiRepository$getPaymentMethods$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeApiRepository$getPaymentMethods$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ApiRequest createGet = this.apiRequestFactory.createGet(INSTANCE.getPaymentMethodsUrl$payments_core_release(), options, listPaymentMethodsParams.toParamMap());
                    PaymentMethodsListJsonParser paymentMethodsListJsonParser = new PaymentMethodsListJsonParser();
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$getPaymentMethods$paymentMethodsList$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                            StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                            paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                            stripeApiRepository.fireAnalyticsRequest$payments_core_release(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.CustomerRetrievePaymentMethods, set, null, null, null, 28, null));
                        }
                    };
                    stripeApiRepository$getPaymentMethods$1.label = 1;
                    obj = fetchStripeModel(createGet, paymentMethodsListJsonParser, function0, stripeApiRepository$getPaymentMethods$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                PaymentMethodsList paymentMethodsList = (PaymentMethodsList) obj;
                List<PaymentMethod> paymentMethods = paymentMethodsList != null ? null : paymentMethodsList.getPaymentMethods();
                return paymentMethods != null ? CollectionsKt.emptyList() : paymentMethods;
            }
        }
        stripeApiRepository$getPaymentMethods$1 = new StripeApiRepository$getPaymentMethods$1(this, continuation);
        Object obj2 = stripeApiRepository$getPaymentMethods$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeApiRepository$getPaymentMethods$1.label;
        if (i != 0) {
        }
        PaymentMethodsList paymentMethodsList2 = (PaymentMethodsList) obj2;
        if (paymentMethodsList2 != null) {
        }
        if (paymentMethods != null) {
        }
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object setDefaultCustomerSource$payments_core_release(String str, String str2, final Set<String> set, String str3, final String str4, ApiRequest.Options options, Continuation<? super Customer> continuation) throws InvalidRequestException, APIConnectionException, APIException, AuthenticationException, CardException {
        return fetchStripeModel(this.apiRequestFactory.createPost(INSTANCE.getRetrieveCustomerUrl$payments_core_release(str), options, MapsKt.mapOf(TuplesKt.to("default_source", str3))), new CustomerJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$setDefaultCustomerSource$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.CustomerSetDefaultSource, set, str4, null, null, 24, null));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object setCustomerShippingInfo$payments_core_release(String str, String str2, final Set<String> set, ShippingInformation shippingInformation, ApiRequest.Options options, Continuation<? super Customer> continuation) throws InvalidRequestException, APIConnectionException, APIException, AuthenticationException, CardException {
        return fetchStripeModel(this.apiRequestFactory.createPost(INSTANCE.getRetrieveCustomerUrl$payments_core_release(str), options, MapsKt.mapOf(TuplesKt.to(FirebaseAnalytics.Param.SHIPPING, shippingInformation.toParamMap()))), new CustomerJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$setCustomerShippingInfo$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.CustomerSetShippingInfo, set, null, null, null, 28, null));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object retrieveCustomer$payments_core_release(String str, final Set<String> set, ApiRequest.Options options, Continuation<? super Customer> continuation) throws InvalidRequestException, APIConnectionException, APIException, AuthenticationException, CardException {
        return fetchStripeModel(ApiRequest.Factory.createGet$default(this.apiRequestFactory, INSTANCE.getRetrieveCustomerUrl$payments_core_release(str), options, null, 4, null), new CustomerJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$retrieveCustomer$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.CustomerRetrieve, set, null, null, null, 28, null));
            }
        }, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006a A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.stripe.android.networking.StripeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object retrieveIssuingCardPin$payments_core_release(String str, String str2, String str3, ApiRequest.Options options, Continuation<? super String> continuation) throws InvalidRequestException, APIConnectionException, APIException, AuthenticationException, CardException, JSONException {
        StripeApiRepository$retrieveIssuingCardPin$1 stripeApiRepository$retrieveIssuingCardPin$1;
        int i;
        IssuingCardPin issuingCardPin;
        if (continuation instanceof StripeApiRepository$retrieveIssuingCardPin$1) {
            stripeApiRepository$retrieveIssuingCardPin$1 = (StripeApiRepository$retrieveIssuingCardPin$1) continuation;
            if ((stripeApiRepository$retrieveIssuingCardPin$1.label & Integer.MIN_VALUE) != 0) {
                stripeApiRepository$retrieveIssuingCardPin$1.label -= Integer.MIN_VALUE;
                Object obj = stripeApiRepository$retrieveIssuingCardPin$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeApiRepository$retrieveIssuingCardPin$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ApiRequest.Factory factory = this.apiRequestFactory;
                    Companion companion = INSTANCE;
                    ApiRequest createGet = factory.createGet(companion.getIssuingCardPinUrl$payments_core_release(str), options, MapsKt.mapOf(TuplesKt.to("verification", companion.createVerificationParam(str2, str3))));
                    IssuingCardPinJsonParser issuingCardPinJsonParser = new IssuingCardPinJsonParser();
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$retrieveIssuingCardPin$issuingCardPin$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            StripeApiRepository.this.fireAnalyticsRequest(PaymentAnalyticsEvent.IssuingRetrievePin);
                        }
                    };
                    stripeApiRepository$retrieveIssuingCardPin$1.label = 1;
                    obj = fetchStripeModel(createGet, issuingCardPinJsonParser, function0, stripeApiRepository$retrieveIssuingCardPin$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                issuingCardPin = (IssuingCardPin) obj;
                if (issuingCardPin != null) {
                    return null;
                }
                return issuingCardPin.getPin();
            }
        }
        stripeApiRepository$retrieveIssuingCardPin$1 = new StripeApiRepository$retrieveIssuingCardPin$1(this, continuation);
        Object obj2 = stripeApiRepository$retrieveIssuingCardPin$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeApiRepository$retrieveIssuingCardPin$1.label;
        if (i != 0) {
        }
        issuingCardPin = (IssuingCardPin) obj2;
        if (issuingCardPin != null) {
        }
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object updateIssuingCardPin$payments_core_release(String str, String str2, String str3, String str4, ApiRequest.Options options, Continuation<? super Unit> continuation) throws InvalidRequestException, APIConnectionException, APIException, AuthenticationException, CardException {
        ApiRequest.Factory factory = this.apiRequestFactory;
        Companion companion = INSTANCE;
        Object makeApiRequest$payments_core_release = makeApiRequest$payments_core_release(factory.createPost(companion.getIssuingCardPinUrl$payments_core_release(str), options, MapsKt.mapOf(TuplesKt.to("verification", companion.createVerificationParam(str3, str4)), TuplesKt.to("pin", str2))), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$updateIssuingCardPin$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StripeApiRepository.this.fireAnalyticsRequest(PaymentAnalyticsEvent.IssuingUpdatePin);
            }
        }, continuation);
        return makeApiRequest$payments_core_release == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? makeApiRequest$payments_core_release : Unit.INSTANCE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:22|23))(3:24|25|(1:27))|11|(3:13|14|(2:16|17)(1:19))(2:20|21)))|30|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008a, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008b, code lost:
    
        r12 = kotlin.Result.INSTANCE;
        r11 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r11));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0079 A[Catch: all -> 0x008a, TryCatch #0 {all -> 0x008a, blocks: (B:10:0x0026, B:11:0x0075, B:13:0x0079, B:20:0x007e, B:21:0x0089, B:25:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007e A[Catch: all -> 0x008a, TryCatch #0 {all -> 0x008a, blocks: (B:10:0x0026, B:11:0x0075, B:13:0x0079, B:20:0x007e, B:21:0x0089, B:25:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.stripe.android.networking.StripeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getFpxBankStatus$payments_core_release(ApiRequest.Options options, Continuation<? super BankStatuses> continuation) {
        StripeApiRepository$getFpxBankStatus$1 stripeApiRepository$getFpxBankStatus$1;
        int i;
        BankStatuses bankStatuses;
        if (continuation instanceof StripeApiRepository$getFpxBankStatus$1) {
            stripeApiRepository$getFpxBankStatus$1 = (StripeApiRepository$getFpxBankStatus$1) continuation;
            if ((stripeApiRepository$getFpxBankStatus$1.label & Integer.MIN_VALUE) != 0) {
                stripeApiRepository$getFpxBankStatus$1.label -= Integer.MIN_VALUE;
                Object obj = stripeApiRepository$getFpxBankStatus$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeApiRepository$getFpxBankStatus$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    StripeApiRepository stripeApiRepository = this;
                    ApiRequest createGet = this.apiRequestFactory.createGet(INSTANCE.getApiUrl("fpx/bank_statuses"), ApiRequest.Options.copy$default(options, null, null, null, 5, null), MapsKt.mapOf(TuplesKt.to("account_holder_type", "individual")));
                    FpxBankStatusesJsonParser fpxBankStatusesJsonParser = new FpxBankStatusesJsonParser();
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$getFpxBankStatus$2$fpxBankStatuses$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            StripeApiRepository.this.fireAnalyticsRequest(PaymentAnalyticsEvent.FpxBankStatusesRetrieve);
                        }
                    };
                    stripeApiRepository$getFpxBankStatus$1.label = 1;
                    obj = fetchStripeModel(createGet, fpxBankStatusesJsonParser, function0, stripeApiRepository$getFpxBankStatus$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                bankStatuses = (BankStatuses) obj;
                if (bankStatuses != null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                Object m4812constructorimpl = Result.m4812constructorimpl(bankStatuses);
                return Result.m4818isFailureimpl(m4812constructorimpl) ? new BankStatuses(null, 1, null) : m4812constructorimpl;
            }
        }
        stripeApiRepository$getFpxBankStatus$1 = new StripeApiRepository$getFpxBankStatus$1(this, continuation);
        Object obj2 = stripeApiRepository$getFpxBankStatus$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeApiRepository$getFpxBankStatus$1.label;
        if (i != 0) {
        }
        bankStatuses = (BankStatuses) obj2;
        if (bankStatuses != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.stripe.android.networking.StripeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getCardMetadata$payments_core_release(Bin bin, ApiRequest.Options options, Continuation<? super CardMetadata> continuation) {
        StripeApiRepository$getCardMetadata$1 stripeApiRepository$getCardMetadata$1;
        int i;
        StripeApiRepository stripeApiRepository;
        Object m4812constructorimpl;
        if (continuation instanceof StripeApiRepository$getCardMetadata$1) {
            stripeApiRepository$getCardMetadata$1 = (StripeApiRepository$getCardMetadata$1) continuation;
            if ((stripeApiRepository$getCardMetadata$1.label & Integer.MIN_VALUE) != 0) {
                stripeApiRepository$getCardMetadata$1.label -= Integer.MIN_VALUE;
                Object obj = stripeApiRepository$getCardMetadata$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeApiRepository$getCardMetadata$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        StripeApiRepository stripeApiRepository2 = this;
                        ApiRequest createGet = this.apiRequestFactory.createGet(INSTANCE.getEdgeUrl("card-metadata"), ApiRequest.Options.copy$default(options, null, null, null, 5, null), MapsKt.mapOf(TuplesKt.to(SDKConstants.PARAM_KEY, options.getApiKey$payments_core_release()), TuplesKt.to("bin_prefix", bin.getValue$payments_core_release())));
                        CardMetadataJsonParser cardMetadataJsonParser = new CardMetadataJsonParser(bin);
                        StripeApiRepository$getCardMetadata$2$1 stripeApiRepository$getCardMetadata$2$1 = new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$getCardMetadata$2$1
                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }
                        };
                        stripeApiRepository$getCardMetadata$1.L$0 = this;
                        stripeApiRepository$getCardMetadata$1.label = 1;
                        obj = fetchStripeModel(createGet, cardMetadataJsonParser, stripeApiRepository$getCardMetadata$2$1, stripeApiRepository$getCardMetadata$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        stripeApiRepository = this;
                    } catch (Throwable th) {
                        th = th;
                        stripeApiRepository = this;
                        Result.Companion companion2 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        if (Result.m4815exceptionOrNullimpl(m4812constructorimpl) != null) {
                        }
                        if (Result.m4818isFailureimpl(m4812constructorimpl)) {
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    stripeApiRepository = (StripeApiRepository) stripeApiRepository$getCardMetadata$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion22 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        if (Result.m4815exceptionOrNullimpl(m4812constructorimpl) != null) {
                        }
                        if (Result.m4818isFailureimpl(m4812constructorimpl)) {
                        }
                    }
                }
                m4812constructorimpl = Result.m4812constructorimpl((CardMetadata) obj);
                if (Result.m4815exceptionOrNullimpl(m4812constructorimpl) != null) {
                    stripeApiRepository.fireAnalyticsRequest(PaymentAnalyticsEvent.CardMetadataLoadFailure);
                }
                if (Result.m4818isFailureimpl(m4812constructorimpl)) {
                    return m4812constructorimpl;
                }
                return null;
            }
        }
        stripeApiRepository$getCardMetadata$1 = new StripeApiRepository$getCardMetadata$1(this, continuation);
        Object obj2 = stripeApiRepository$getCardMetadata$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeApiRepository$getCardMetadata$1.label;
        if (i != 0) {
        }
        m4812constructorimpl = Result.m4812constructorimpl((CardMetadata) obj2);
        if (Result.m4815exceptionOrNullimpl(m4812constructorimpl) != null) {
        }
        if (Result.m4818isFailureimpl(m4812constructorimpl)) {
        }
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object start3ds2Auth$payments_core_release(Stripe3ds2AuthParams stripe3ds2AuthParams, ApiRequest.Options options, Continuation<? super Stripe3ds2AuthResult> continuation) {
        return fetchStripeModel(this.apiRequestFactory.createPost(INSTANCE.getApiUrl("3ds2/authenticate"), options, stripe3ds2AuthParams.toParamMap()), new Stripe3ds2AuthResultJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$start3ds2Auth$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.Auth3ds2Start, null, null, null, null, 30, null));
            }
        }, continuation);
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object complete3ds2Auth$payments_core_release(String str, ApiRequest.Options options, Continuation<? super Stripe3ds2AuthResult> continuation) {
        return fetchStripeModel(this.apiRequestFactory.createPost(INSTANCE.getApiUrl("3ds2/challenge_complete"), options, MapsKt.mapOf(TuplesKt.to("source", str))), new Stripe3ds2AuthResultJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$complete3ds2Auth$2
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        }, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.stripe.android.networking.StripeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object createFile$payments_core_release(StripeFileParams stripeFileParams, ApiRequest.Options options, Continuation<? super StripeFile> continuation) {
        StripeApiRepository$createFile$1 stripeApiRepository$createFile$1;
        int i;
        if (continuation instanceof StripeApiRepository$createFile$1) {
            stripeApiRepository$createFile$1 = (StripeApiRepository$createFile$1) continuation;
            if ((stripeApiRepository$createFile$1.label & Integer.MIN_VALUE) != 0) {
                stripeApiRepository$createFile$1.label -= Integer.MIN_VALUE;
                Object obj = stripeApiRepository$createFile$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeApiRepository$createFile$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    FileUploadRequest fileUploadRequest = new FileUploadRequest(stripeFileParams, options, this.appInfo, null, 8, null);
                    Function1<? super RequestId, Unit> function1 = new Function1<RequestId, Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$createFile$response$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(RequestId requestId) {
                            invoke2(requestId);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(RequestId requestId) {
                            StripeApiRepository.this.fireAnalyticsRequest(PaymentAnalyticsEvent.FileCreate);
                        }
                    };
                    stripeApiRepository$createFile$1.label = 1;
                    obj = makeFileUploadRequest$payments_core_release(fileUploadRequest, function1, stripeApiRepository$createFile$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new StripeFileJsonParser().parse(StripeResponseKtxKt.responseJson((StripeResponse) obj));
            }
        }
        stripeApiRepository$createFile$1 = new StripeApiRepository$createFile$1(this, continuation);
        Object obj2 = stripeApiRepository$createFile$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeApiRepository$createFile$1.label;
        if (i != 0) {
        }
        return new StripeFileJsonParser().parse(StripeResponseKtxKt.responseJson((StripeResponse) obj2));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.stripe.android.networking.StripeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object retrieveObject$payments_core_release(String str, ApiRequest.Options options, Continuation<? super JSONObject> continuation) throws IllegalArgumentException, InvalidRequestException, APIConnectionException, APIException, CardException, AuthenticationException {
        StripeApiRepository$retrieveObject$1 stripeApiRepository$retrieveObject$1;
        int i;
        if (continuation instanceof StripeApiRepository$retrieveObject$1) {
            stripeApiRepository$retrieveObject$1 = (StripeApiRepository$retrieveObject$1) continuation;
            if ((stripeApiRepository$retrieveObject$1.label & Integer.MIN_VALUE) != 0) {
                stripeApiRepository$retrieveObject$1.label -= Integer.MIN_VALUE;
                Object obj = stripeApiRepository$retrieveObject$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeApiRepository$retrieveObject$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!StripeUrlUtils.INSTANCE.isStripeUrl$payments_core_release(str)) {
                        throw new IllegalArgumentException(Intrinsics.stringPlus("Unrecognized domain: ", str));
                    }
                    ApiRequest createGet$default = ApiRequest.Factory.createGet$default(this.apiRequestFactory, str, options, null, 4, null);
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$retrieveObject$response$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            StripeApiRepository.this.fireAnalyticsRequest(PaymentAnalyticsEvent.StripeUrlRetrieve);
                        }
                    };
                    stripeApiRepository$retrieveObject$1.label = 1;
                    obj = makeApiRequest$payments_core_release(createGet$default, function0, stripeApiRepository$retrieveObject$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return StripeResponseKtxKt.responseJson((StripeResponse) obj);
            }
        }
        stripeApiRepository$retrieveObject$1 = new StripeApiRepository$retrieveObject$1(this, continuation);
        Object obj2 = stripeApiRepository$retrieveObject$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeApiRepository$retrieveObject$1.label;
        if (i != 0) {
        }
        return StripeResponseKtxKt.responseJson((StripeResponse) obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00dd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0066 A[Catch: all -> 0x0042, TRY_ENTER, TryCatch #0 {all -> 0x0042, blocks: (B:22:0x003e, B:24:0x0066, B:30:0x006d, B:31:0x0078), top: B:21:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:22:0x003e, B:24:0x0066, B:30:0x006d, B:31:0x0078), top: B:21:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.stripe.android.networking.StripeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object createRadarSession$payments_core_release(ApiRequest.Options options, Continuation<? super RadarSession> continuation) {
        StripeApiRepository$createRadarSession$1 stripeApiRepository$createRadarSession$1;
        Object obj;
        int i;
        final StripeApiRepository stripeApiRepository;
        Object m4812constructorimpl;
        Throwable m4815exceptionOrNullimpl;
        if (continuation instanceof StripeApiRepository$createRadarSession$1) {
            stripeApiRepository$createRadarSession$1 = (StripeApiRepository$createRadarSession$1) continuation;
            if ((stripeApiRepository$createRadarSession$1.label & Integer.MIN_VALUE) != 0) {
                stripeApiRepository$createRadarSession$1.label -= Integer.MIN_VALUE;
                obj = stripeApiRepository$createRadarSession$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeApiRepository$createRadarSession$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        StripeApiRepository stripeApiRepository2 = this;
                        if (!Stripe.INSTANCE.getAdvancedFraudSignalsEnabled()) {
                            throw new IllegalArgumentException("Stripe.advancedFraudSignalsEnabled must be set to 'true' to create a Radar Session.".toString());
                        }
                        FraudDetectionDataRepository fraudDetectionDataRepository = this.fraudDetectionDataRepository;
                        stripeApiRepository$createRadarSession$1.L$0 = this;
                        stripeApiRepository$createRadarSession$1.L$1 = options;
                        stripeApiRepository$createRadarSession$1.label = 1;
                        obj = fraudDetectionDataRepository.getLatest(stripeApiRepository$createRadarSession$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        stripeApiRepository = this;
                    } catch (Throwable th) {
                        th = th;
                        stripeApiRepository = this;
                        Result.Companion companion2 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        if (Result.m4819isSuccessimpl(m4812constructorimpl)) {
                        }
                        Object m4812constructorimpl2 = Result.m4812constructorimpl(m4812constructorimpl);
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl2);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        m4812constructorimpl = (RadarSession) obj;
                        Object m4812constructorimpl22 = Result.m4812constructorimpl(m4812constructorimpl);
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl22);
                        if (m4815exceptionOrNullimpl != null) {
                            return m4812constructorimpl22;
                        }
                        throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                    }
                    options = (ApiRequest.Options) stripeApiRepository$createRadarSession$1.L$1;
                    stripeApiRepository = (StripeApiRepository) stripeApiRepository$createRadarSession$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion22 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        if (Result.m4819isSuccessimpl(m4812constructorimpl)) {
                        }
                        Object m4812constructorimpl222 = Result.m4812constructorimpl(m4812constructorimpl);
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl222);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                    }
                }
                if (obj != null) {
                    throw new IllegalArgumentException("Could not obtain fraud data required to create a Radar Session.".toString());
                }
                m4812constructorimpl = Result.m4812constructorimpl((FraudDetectionData) obj);
                if (Result.m4819isSuccessimpl(m4812constructorimpl)) {
                    Result.Companion companion3 = Result.INSTANCE;
                    ApiRequest createPost = stripeApiRepository.apiRequestFactory.createPost(INSTANCE.getApiUrl("radar/session"), options, MapsKt.plus(((FraudDetectionData) m4812constructorimpl).getParams(), buildPaymentUserAgentPair$default(stripeApiRepository, null, 1, null)));
                    RadarSessionJsonParser radarSessionJsonParser = new RadarSessionJsonParser();
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$createRadarSession$3$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                            StripeApiRepository stripeApiRepository3 = StripeApiRepository.this;
                            paymentAnalyticsRequestFactory = stripeApiRepository3.paymentAnalyticsRequestFactory;
                            stripeApiRepository3.fireAnalyticsRequest$payments_core_release(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.RadarSessionCreate, null, null, null, null, 30, null));
                        }
                    };
                    stripeApiRepository$createRadarSession$1.L$0 = null;
                    stripeApiRepository$createRadarSession$1.L$1 = null;
                    stripeApiRepository$createRadarSession$1.label = 2;
                    obj = stripeApiRepository.fetchStripeModel(createPost, radarSessionJsonParser, function0, stripeApiRepository$createRadarSession$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    m4812constructorimpl = (RadarSession) obj;
                }
                Object m4812constructorimpl2222 = Result.m4812constructorimpl(m4812constructorimpl);
                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl2222);
                if (m4815exceptionOrNullimpl != null) {
                }
            }
        }
        stripeApiRepository$createRadarSession$1 = new StripeApiRepository$createRadarSession$1(this, continuation);
        obj = stripeApiRepository$createRadarSession$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeApiRepository$createRadarSession$1.label;
        if (i != 0) {
        }
        if (obj != null) {
        }
    }

    @Override // com.stripe.android.networking.StripeRepository
    public Object lookupConsumerSession(String str, ApiRequest.Options options, Continuation<? super ConsumerSessionLookup> continuation) {
        ApiRequest.Factory factory = this.apiRequestFactory;
        String consumerSessionLookupUrl$payments_core_release = INSTANCE.getConsumerSessionLookupUrl$payments_core_release();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return fetchStripeModel(factory.createPost(consumerSessionLookupUrl$payments_core_release, options, MapsKt.mapOf(TuplesKt.to("email_address", lowerCase))), new ConsumerSessionLookupJsonParser(), new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$lookupConsumerSession$2
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        }, continuation);
    }

    public final String getDetachPaymentMethodUrl$payments_core_release(String paymentMethodId) {
        Intrinsics.checkNotNullParameter(paymentMethodId, "paymentMethodId");
        return INSTANCE.getApiUrl("payment_methods/%s/detach", paymentMethodId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T extends StripeIntent> Object retrieveStripeIntentWithOrderedPaymentMethods(String str, ApiRequest.Options options, Locale locale, PaymentMethodPreferenceJsonParser<? extends T> paymentMethodPreferenceJsonParser, final PaymentAnalyticsEvent paymentAnalyticsEvent, Continuation<? super T> continuation) {
        if (options.getApiKeyIsUserKey$payments_core_release()) {
            return null;
        }
        fireFraudDetectionDataRequest();
        return fetchStripeModel(this.apiRequestFactory.createGet(INSTANCE.getApiUrl("elements/sessions"), options, MapsKt.plus(createClientSecretParam(str, CollectionsKt.listOf("payment_method_preference." + paymentMethodPreferenceJsonParser.getStripeIntentFieldName() + ".payment_method")), MapsKt.mapOf(TuplesKt.to("type", paymentMethodPreferenceJsonParser.getStripeIntentFieldName()), TuplesKt.to("locale", locale.toLanguageTag())))), paymentMethodPreferenceJsonParser, new Function0<Unit>() { // from class: com.stripe.android.networking.StripeApiRepository$retrieveStripeIntentWithOrderedPaymentMethods$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
                StripeApiRepository stripeApiRepository = StripeApiRepository.this;
                paymentAnalyticsRequestFactory = stripeApiRepository.paymentAnalyticsRequestFactory;
                stripeApiRepository.fireAnalyticsRequest$payments_core_release(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(paymentAnalyticsRequestFactory, paymentAnalyticsEvent, null, null, null, null, 30, null));
            }
        }, continuation);
    }

    private final void handleApiError(StripeResponse<String> response) throws InvalidRequestException, AuthenticationException, CardException, APIException {
        RequestId requestId = response.getRequestId();
        String value = requestId == null ? null : requestId.getValue();
        int code = response.getCode();
        StripeError parse = new StripeErrorJsonParser().parse(StripeResponseKtxKt.responseJson(response));
        if (code != 429) {
            switch (code) {
                case 400:
                case 404:
                    throw new InvalidRequestException(parse, value, code, null, null, 24, null);
                case 401:
                    throw new AuthenticationException(parse, value);
                case 402:
                    throw new CardException(parse, value);
                case 403:
                    throw new PermissionException(parse, value);
                default:
                    throw new APIException(parse, value, code, null, null, 24, null);
            }
        }
        throw new RateLimitException(parse, value, null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <ModelType extends StripeModel> Object fetchStripeModel(ApiRequest apiRequest, ModelJsonParser<? extends ModelType> modelJsonParser, Function0<Unit> function0, Continuation<? super ModelType> continuation) {
        StripeApiRepository$fetchStripeModel$1 stripeApiRepository$fetchStripeModel$1;
        int i;
        if (continuation instanceof StripeApiRepository$fetchStripeModel$1) {
            stripeApiRepository$fetchStripeModel$1 = (StripeApiRepository$fetchStripeModel$1) continuation;
            if ((stripeApiRepository$fetchStripeModel$1.label & Integer.MIN_VALUE) != 0) {
                stripeApiRepository$fetchStripeModel$1.label -= Integer.MIN_VALUE;
                Object obj = stripeApiRepository$fetchStripeModel$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeApiRepository$fetchStripeModel$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    stripeApiRepository$fetchStripeModel$1.L$0 = modelJsonParser;
                    stripeApiRepository$fetchStripeModel$1.label = 1;
                    obj = makeApiRequest$payments_core_release(apiRequest, function0, stripeApiRepository$fetchStripeModel$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    modelJsonParser = (ModelJsonParser) stripeApiRepository$fetchStripeModel$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return modelJsonParser.parse(StripeResponseKtxKt.responseJson((StripeResponse) obj));
            }
        }
        stripeApiRepository$fetchStripeModel$1 = new StripeApiRepository$fetchStripeModel$1(this, continuation);
        Object obj2 = stripeApiRepository$fetchStripeModel$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeApiRepository$fetchStripeModel$1.label;
        if (i != 0) {
        }
        return modelJsonParser.parse(StripeResponseKtxKt.responseJson((StripeResponse) obj2));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|(1:(4:9|10|11|12)(2:34|35))(4:36|37|38|(1:40)(1:41))|13|14|15|(4:17|(1:19)|20|21)(2:23|(2:25|26)(1:27))))|45|6|(0)(0)|13|14|15|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object makeApiRequest$payments_core_release(ApiRequest apiRequest, Function0<Unit> function0, Continuation<? super StripeResponse<String>> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, CardException, APIException {
        StripeApiRepository$makeApiRequest$1 stripeApiRepository$makeApiRequest$1;
        int i;
        DnsCacheData disableDnsCache;
        StripeApiRepository stripeApiRepository;
        Object executeRequest;
        Object m4812constructorimpl;
        Throwable m4815exceptionOrNullimpl;
        if (continuation instanceof StripeApiRepository$makeApiRequest$1) {
            stripeApiRepository$makeApiRequest$1 = (StripeApiRepository$makeApiRequest$1) continuation;
            if ((stripeApiRepository$makeApiRequest$1.label & Integer.MIN_VALUE) != 0) {
                stripeApiRepository$makeApiRequest$1.label -= Integer.MIN_VALUE;
                Object obj = stripeApiRepository$makeApiRequest$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeApiRepository$makeApiRequest$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    disableDnsCache = disableDnsCache();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        StripeApiRepository stripeApiRepository2 = this;
                        stripeApiRepository$makeApiRequest$1.L$0 = this;
                        stripeApiRepository$makeApiRequest$1.L$1 = apiRequest;
                        stripeApiRepository$makeApiRequest$1.L$2 = function0;
                        stripeApiRepository$makeApiRequest$1.L$3 = disableDnsCache;
                        stripeApiRepository$makeApiRequest$1.label = 1;
                        executeRequest = this.stripeNetworkClient.executeRequest(apiRequest, stripeApiRepository$makeApiRequest$1);
                        if (executeRequest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        stripeApiRepository = this;
                    } catch (Throwable th) {
                        th = th;
                        stripeApiRepository = this;
                        Result.Companion companion2 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        function0.invoke();
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                    }
                } else if (i == 1) {
                    DnsCacheData dnsCacheData = (DnsCacheData) stripeApiRepository$makeApiRequest$1.L$3;
                    function0 = (Function0) stripeApiRepository$makeApiRequest$1.L$2;
                    ApiRequest apiRequest2 = (ApiRequest) stripeApiRepository$makeApiRequest$1.L$1;
                    StripeApiRepository stripeApiRepository3 = (StripeApiRepository) stripeApiRepository$makeApiRequest$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        disableDnsCache = dnsCacheData;
                        apiRequest = apiRequest2;
                        stripeApiRepository = stripeApiRepository3;
                        executeRequest = obj;
                    } catch (Throwable th2) {
                        disableDnsCache = dnsCacheData;
                        apiRequest = apiRequest2;
                        stripeApiRepository = stripeApiRepository3;
                        th = th2;
                        Result.Companion companion22 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        function0.invoke();
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m4812constructorimpl = Result.m4812constructorimpl((StripeResponse) executeRequest);
                function0.invoke();
                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                if (m4815exceptionOrNullimpl != null) {
                    if (m4815exceptionOrNullimpl instanceof IOException) {
                        throw APIConnectionException.INSTANCE.create((IOException) m4815exceptionOrNullimpl, apiRequest.getBaseUrl$payments_core_release());
                    }
                    throw m4815exceptionOrNullimpl;
                }
                StripeResponse<String> stripeResponse = (StripeResponse) m4812constructorimpl;
                if (stripeResponse.getIsError()) {
                    stripeApiRepository.handleApiError(stripeResponse);
                }
                stripeApiRepository.resetDnsCache(disableDnsCache);
                return stripeResponse;
            }
        }
        stripeApiRepository$makeApiRequest$1 = new StripeApiRepository$makeApiRequest$1(this, continuation);
        Object obj2 = stripeApiRepository$makeApiRequest$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeApiRepository$makeApiRequest$1.label;
        if (i != 0) {
        }
        m4812constructorimpl = Result.m4812constructorimpl((StripeResponse) executeRequest);
        function0.invoke();
        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
        if (m4815exceptionOrNullimpl != null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:1|(2:3|(11:5|6|(1:(4:9|10|11|12)(2:41|42))(4:43|44|45|(1:47)(1:48))|13|14|15|(1:17)(1:34)|18|(1:20)|21|(4:23|(1:25)|26|27)(2:29|(2:31|32)(1:33))))|52|6|(0)(0)|13|14|15|(0)(0)|18|(0)|21|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object makeFileUploadRequest$payments_core_release(FileUploadRequest fileUploadRequest, Function1<? super RequestId, Unit> function1, Continuation<? super StripeResponse<String>> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, CardException, APIException {
        StripeApiRepository$makeFileUploadRequest$1 stripeApiRepository$makeFileUploadRequest$1;
        int i;
        DnsCacheData disableDnsCache;
        StripeApiRepository stripeApiRepository;
        Object executeRequest;
        Object m4812constructorimpl;
        Throwable m4815exceptionOrNullimpl;
        if (continuation instanceof StripeApiRepository$makeFileUploadRequest$1) {
            stripeApiRepository$makeFileUploadRequest$1 = (StripeApiRepository$makeFileUploadRequest$1) continuation;
            if ((stripeApiRepository$makeFileUploadRequest$1.label & Integer.MIN_VALUE) != 0) {
                stripeApiRepository$makeFileUploadRequest$1.label -= Integer.MIN_VALUE;
                Object obj = stripeApiRepository$makeFileUploadRequest$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeApiRepository$makeFileUploadRequest$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    disableDnsCache = disableDnsCache();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        StripeApiRepository stripeApiRepository2 = this;
                        stripeApiRepository$makeFileUploadRequest$1.L$0 = this;
                        stripeApiRepository$makeFileUploadRequest$1.L$1 = fileUploadRequest;
                        stripeApiRepository$makeFileUploadRequest$1.L$2 = function1;
                        stripeApiRepository$makeFileUploadRequest$1.L$3 = disableDnsCache;
                        stripeApiRepository$makeFileUploadRequest$1.label = 1;
                        executeRequest = this.stripeNetworkClient.executeRequest(fileUploadRequest, stripeApiRepository$makeFileUploadRequest$1);
                        if (executeRequest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        stripeApiRepository = this;
                    } catch (Throwable th) {
                        th = th;
                        stripeApiRepository = this;
                        Result.Companion companion2 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        StripeResponse stripeResponse = (StripeResponse) (Result.m4818isFailureimpl(m4812constructorimpl) ? null : m4812constructorimpl);
                        function1.invoke(stripeResponse != null ? stripeResponse.getRequestId() : null);
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                    }
                } else if (i == 1) {
                    DnsCacheData dnsCacheData = (DnsCacheData) stripeApiRepository$makeFileUploadRequest$1.L$3;
                    function1 = (Function1) stripeApiRepository$makeFileUploadRequest$1.L$2;
                    FileUploadRequest fileUploadRequest2 = (FileUploadRequest) stripeApiRepository$makeFileUploadRequest$1.L$1;
                    StripeApiRepository stripeApiRepository3 = (StripeApiRepository) stripeApiRepository$makeFileUploadRequest$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        disableDnsCache = dnsCacheData;
                        fileUploadRequest = fileUploadRequest2;
                        stripeApiRepository = stripeApiRepository3;
                        executeRequest = obj;
                    } catch (Throwable th2) {
                        disableDnsCache = dnsCacheData;
                        fileUploadRequest = fileUploadRequest2;
                        stripeApiRepository = stripeApiRepository3;
                        th = th2;
                        Result.Companion companion22 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        StripeResponse stripeResponse2 = (StripeResponse) (Result.m4818isFailureimpl(m4812constructorimpl) ? null : m4812constructorimpl);
                        function1.invoke(stripeResponse2 != null ? stripeResponse2.getRequestId() : null);
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m4812constructorimpl = Result.m4812constructorimpl((StripeResponse) executeRequest);
                StripeResponse stripeResponse22 = (StripeResponse) (Result.m4818isFailureimpl(m4812constructorimpl) ? null : m4812constructorimpl);
                function1.invoke(stripeResponse22 != null ? stripeResponse22.getRequestId() : null);
                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                if (m4815exceptionOrNullimpl != null) {
                    if (m4815exceptionOrNullimpl instanceof IOException) {
                        throw APIConnectionException.INSTANCE.create((IOException) m4815exceptionOrNullimpl, fileUploadRequest.getUrl());
                    }
                    throw m4815exceptionOrNullimpl;
                }
                StripeResponse<String> stripeResponse3 = (StripeResponse) m4812constructorimpl;
                if (stripeResponse3.getIsError()) {
                    stripeApiRepository.handleApiError(stripeResponse3);
                }
                stripeApiRepository.resetDnsCache(disableDnsCache);
                return stripeResponse3;
            }
        }
        stripeApiRepository$makeFileUploadRequest$1 = new StripeApiRepository$makeFileUploadRequest$1(this, continuation);
        Object obj2 = stripeApiRepository$makeFileUploadRequest$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeApiRepository$makeFileUploadRequest$1.label;
        if (i != 0) {
        }
        m4812constructorimpl = Result.m4812constructorimpl((StripeResponse) executeRequest);
        StripeResponse stripeResponse222 = (StripeResponse) (Result.m4818isFailureimpl(m4812constructorimpl) ? null : m4812constructorimpl);
        function1.invoke(stripeResponse222 != null ? stripeResponse222.getRequestId() : null);
        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
        if (m4815exceptionOrNullimpl != null) {
        }
    }

    private final DnsCacheData disableDnsCache() {
        Object m4812constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            StripeApiRepository stripeApiRepository = this;
            String property = Security.getProperty(DNS_CACHE_TTL_PROPERTY_NAME);
            Security.setProperty(DNS_CACHE_TTL_PROPERTY_NAME, AppEventsConstants.EVENT_PARAM_VALUE_NO);
            m4812constructorimpl = Result.m4812constructorimpl(new DnsCacheData.Success(property));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
        }
        DnsCacheData.Failure failure = DnsCacheData.Failure.INSTANCE;
        if (Result.m4818isFailureimpl(m4812constructorimpl)) {
            m4812constructorimpl = failure;
        }
        return (DnsCacheData) m4812constructorimpl;
    }

    private final void resetDnsCache(DnsCacheData dnsCacheData) {
        if (dnsCacheData instanceof DnsCacheData.Success) {
            String originalDnsCacheTtl = ((DnsCacheData.Success) dnsCacheData).getOriginalDnsCacheTtl();
            if (originalDnsCacheTtl == null) {
                originalDnsCacheTtl = "-1";
            }
            Security.setProperty(DNS_CACHE_TTL_PROPERTY_NAME, originalDnsCacheTtl);
        }
    }

    private final void fireFraudDetectionDataRequest() {
        this.fraudDetectionDataRepository.refresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireAnalyticsRequest(PaymentAnalyticsEvent event) {
        fireAnalyticsRequest$payments_core_release(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(this.paymentAnalyticsRequestFactory, event, null, null, null, null, 30, null));
    }

    public final void fireAnalyticsRequest$payments_core_release(AnalyticsRequest params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.analyticsRequestExecutor.executeAsync(params);
    }

    private final Map<String, Object> createClientSecretParam(String clientSecret, List<String> expandFields) {
        return MapsKt.plus(MapsKt.mapOf(TuplesKt.to("client_secret", clientSecret)), INSTANCE.createExpandParam(expandFields));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Pair buildPaymentUserAgentPair$default(StripeApiRepository stripeApiRepository, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            set = SetsKt.emptySet();
        }
        return stripeApiRepository.buildPaymentUserAgentPair(set);
    }

    private final Pair<String, String> buildPaymentUserAgentPair(Set<String> attribution) {
        return TuplesKt.to(PAYMENT_USER_AGENT, CollectionsKt.joinToString$default(SetsKt.plus(SetsKt.plus(SetsKt.setOf("stripe-android/19.2.0"), (Iterable) this.productUsageTokens), (Iterable) attribution), ";", null, null, 0, null, null, 62, null));
    }

    static /* synthetic */ Map maybeAddPaymentUserAgent$default(StripeApiRepository stripeApiRepository, Map map, PaymentMethodCreateParams paymentMethodCreateParams, SourceParams sourceParams, int i, Object obj) {
        if ((i & 4) != 0) {
            sourceParams = null;
        }
        return stripeApiRepository.maybeAddPaymentUserAgent(map, paymentMethodCreateParams, sourceParams);
    }

    private final Map<String, Object> maybeAddPaymentUserAgent(Map<String, ? extends Object> params, PaymentMethodCreateParams paymentMethodCreateParams, SourceParams sourceParams) {
        Map<String, Object> plus;
        Object obj = params.get("payment_method_data");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            plus = null;
        } else {
            Set attribution$payments_core_release = paymentMethodCreateParams == null ? null : paymentMethodCreateParams.getAttribution$payments_core_release();
            if (attribution$payments_core_release == null) {
                attribution$payments_core_release = SetsKt.emptySet();
            }
            plus = MapsKt.plus(params, TuplesKt.to("payment_method_data", MapsKt.plus(map, buildPaymentUserAgentPair(attribution$payments_core_release))));
        }
        if (plus == null) {
            Object obj2 = params.get(ConfirmPaymentIntentParams.PARAM_SOURCE_DATA);
            Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
            if (map2 == null) {
                return params;
            }
            Set<String> attribution$payments_core_release2 = sourceParams != null ? sourceParams.getAttribution$payments_core_release() : null;
            if (attribution$payments_core_release2 == null) {
                attribution$payments_core_release2 = SetsKt.emptySet();
            }
            plus = MapsKt.plus(params, TuplesKt.to(ConfirmPaymentIntentParams.PARAM_SOURCE_DATA, MapsKt.plus(map2, buildPaymentUserAgentPair(attribution$payments_core_release2))));
            if (plus == null) {
                return params;
            }
        }
        return plus;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object maybeForDashboard(ConfirmPaymentIntentParams confirmPaymentIntentParams, ApiRequest.Options options, Continuation<? super ConfirmPaymentIntentParams> continuation) {
        StripeApiRepository$maybeForDashboard$1 stripeApiRepository$maybeForDashboard$1;
        int i;
        String str;
        if (continuation instanceof StripeApiRepository$maybeForDashboard$1) {
            stripeApiRepository$maybeForDashboard$1 = (StripeApiRepository$maybeForDashboard$1) continuation;
            if ((stripeApiRepository$maybeForDashboard$1.label & Integer.MIN_VALUE) != 0) {
                stripeApiRepository$maybeForDashboard$1.label -= Integer.MIN_VALUE;
                Object obj = stripeApiRepository$maybeForDashboard$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeApiRepository$maybeForDashboard$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!options.getApiKeyIsUserKey$payments_core_release() || confirmPaymentIntentParams.getPaymentMethodCreateParams() == null) {
                        return confirmPaymentIntentParams;
                    }
                    PaymentMethodCreateParams paymentMethodCreateParams = confirmPaymentIntentParams.getPaymentMethodCreateParams();
                    stripeApiRepository$maybeForDashboard$1.L$0 = confirmPaymentIntentParams;
                    stripeApiRepository$maybeForDashboard$1.label = 1;
                    obj = createPaymentMethod(paymentMethodCreateParams, options, stripeApiRepository$maybeForDashboard$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    confirmPaymentIntentParams = (ConfirmPaymentIntentParams) stripeApiRepository$maybeForDashboard$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                PaymentMethod paymentMethod = (PaymentMethod) obj;
                str = paymentMethod != null ? null : paymentMethod.id;
                if (str != null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                return ConfirmPaymentIntentParams.INSTANCE.createForDashboard$payments_core_release(confirmPaymentIntentParams.getClientSecret(), str);
            }
        }
        stripeApiRepository$maybeForDashboard$1 = new StripeApiRepository$maybeForDashboard$1(this, continuation);
        Object obj2 = stripeApiRepository$maybeForDashboard$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeApiRepository$maybeForDashboard$1.label;
        if (i != 0) {
        }
        PaymentMethod paymentMethod2 = (PaymentMethod) obj2;
        if (paymentMethod2 != null) {
        }
        if (str != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StripeApiRepository.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/stripe/android/networking/StripeApiRepository$DnsCacheData;", "", "()V", "Failure", "Success", "Lcom/stripe/android/networking/StripeApiRepository$DnsCacheData$Success;", "Lcom/stripe/android/networking/StripeApiRepository$DnsCacheData$Failure;", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static abstract class DnsCacheData {
        public /* synthetic */ DnsCacheData(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private DnsCacheData() {
        }

        /* compiled from: StripeApiRepository.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/stripe/android/networking/StripeApiRepository$DnsCacheData$Success;", "Lcom/stripe/android/networking/StripeApiRepository$DnsCacheData;", "originalDnsCacheTtl", "", "(Ljava/lang/String;)V", "getOriginalDnsCacheTtl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        /* loaded from: classes5.dex */
        public static final /* data */ class Success extends DnsCacheData {
            public static final int $stable = 0;
            private final String originalDnsCacheTtl;

            public static /* synthetic */ Success copy$default(Success success, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = success.originalDnsCacheTtl;
                }
                return success.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getOriginalDnsCacheTtl() {
                return this.originalDnsCacheTtl;
            }

            public final Success copy(String originalDnsCacheTtl) {
                return new Success(originalDnsCacheTtl);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.originalDnsCacheTtl, ((Success) other).originalDnsCacheTtl);
            }

            public int hashCode() {
                String str = this.originalDnsCacheTtl;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "Success(originalDnsCacheTtl=" + ((Object) this.originalDnsCacheTtl) + ')';
            }

            public final String getOriginalDnsCacheTtl() {
                return this.originalDnsCacheTtl;
            }

            public Success(String str) {
                super(null);
                this.originalDnsCacheTtl = str;
            }
        }

        /* compiled from: StripeApiRepository.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/stripe/android/networking/StripeApiRepository$DnsCacheData$Failure;", "Lcom/stripe/android/networking/StripeApiRepository$DnsCacheData;", "()V", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        /* loaded from: classes5.dex */
        public static final class Failure extends DnsCacheData {
            public static final int $stable = 0;
            public static final Failure INSTANCE = new Failure();

            private Failure() {
                super(null);
            }
        }
    }

    /* compiled from: StripeApiRepository.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b#\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0002J$\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0002J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0001¢\u0006\u0002\b\u0018J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0002J)\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0012\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u001c\"\u00020\u0001H\u0002¢\u0006\u0002\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0001¢\u0006\u0002\b J\u0015\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0001¢\u0006\u0002\b#J\u0015\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H\u0001¢\u0006\u0002\b&J\u0015\u0010'\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0001¢\u0006\u0002\b(J\u0015\u0010)\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H\u0001¢\u0006\u0002\b*J\u001d\u0010+\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0004H\u0001¢\u0006\u0002\b-J\u0010\u0010.\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0002J\u0015\u0010/\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0004H\u0001¢\u0006\u0002\b1J\u0015\u00102\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0001¢\u0006\u0002\b3J\u0015\u00104\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0001¢\u0006\u0002\b5J\u0015\u00106\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0001¢\u0006\u0002\b7J\u0015\u00108\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H\u0001¢\u0006\u0002\b9J\u0015\u0010:\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0004H\u0001¢\u0006\u0002\b;J\u0015\u0010<\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0004H\u0001¢\u0006\u0002\b>R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006?"}, d2 = {"Lcom/stripe/android/networking/StripeApiRepository$Companion;", "", "()V", "DNS_CACHE_TTL_PROPERTY_NAME", "", "PAYMENT_USER_AGENT", "consumerSessionLookupUrl", "getConsumerSessionLookupUrl$payments_core_release", "()Ljava/lang/String;", "paymentMethodsUrl", "getPaymentMethodsUrl$payments_core_release", "sourcesUrl", "getSourcesUrl$payments_core_release", "tokensUrl", "getTokensUrl$payments_core_release", "createExpandParam", "", "", "expandFields", "createVerificationParam", "verificationId", "userOneTimeCode", "getAddCustomerSourceUrl", "customerId", "getAddCustomerSourceUrl$payments_core_release", "getApiUrl", "path", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "getAttachPaymentMethodUrl", "paymentMethodId", "getAttachPaymentMethodUrl$payments_core_release", "getCancelPaymentIntentSourceUrl", "paymentIntentId", "getCancelPaymentIntentSourceUrl$payments_core_release", "getCancelSetupIntentSourceUrl", "setupIntentId", "getCancelSetupIntentSourceUrl$payments_core_release", "getConfirmPaymentIntentUrl", "getConfirmPaymentIntentUrl$payments_core_release", "getConfirmSetupIntentUrl", "getConfirmSetupIntentUrl$payments_core_release", "getDeleteCustomerSourceUrl", "sourceId", "getDeleteCustomerSourceUrl$payments_core_release", "getEdgeUrl", "getIssuingCardPinUrl", "cardId", "getIssuingCardPinUrl$payments_core_release", "getRefreshPaymentIntentUrl", "getRefreshPaymentIntentUrl$payments_core_release", "getRetrieveCustomerUrl", "getRetrieveCustomerUrl$payments_core_release", "getRetrievePaymentIntentUrl", "getRetrievePaymentIntentUrl$payments_core_release", "getRetrieveSetupIntentUrl", "getRetrieveSetupIntentUrl$payments_core_release", "getRetrieveSourceApiUrl", "getRetrieveSourceApiUrl$payments_core_release", "getRetrieveTokenApiUrl", "tokenId", "getRetrieveTokenApiUrl$payments_core_release", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, String> createVerificationParam(String verificationId, String userOneTimeCode) {
            return MapsKt.mapOf(TuplesKt.to("id", verificationId), TuplesKt.to("one_time_code", userOneTimeCode));
        }

        public final /* synthetic */ String getTokensUrl$payments_core_release() {
            return getApiUrl("tokens");
        }

        public final /* synthetic */ String getSourcesUrl$payments_core_release() {
            return getApiUrl(OutcomeConstants.OUTCOME_SOURCES);
        }

        public final /* synthetic */ String getPaymentMethodsUrl$payments_core_release() {
            return getApiUrl("payment_methods");
        }

        public final /* synthetic */ String getConsumerSessionLookupUrl$payments_core_release() {
            return getApiUrl("consumers/sessions/lookup");
        }

        public final /* synthetic */ String getRetrievePaymentIntentUrl$payments_core_release(String paymentIntentId) {
            Intrinsics.checkNotNullParameter(paymentIntentId, "paymentIntentId");
            return getApiUrl("payment_intents/%s", paymentIntentId);
        }

        public final /* synthetic */ String getRefreshPaymentIntentUrl$payments_core_release(String paymentIntentId) {
            Intrinsics.checkNotNullParameter(paymentIntentId, "paymentIntentId");
            return getApiUrl("payment_intents/%s/refresh", paymentIntentId);
        }

        public final /* synthetic */ String getConfirmPaymentIntentUrl$payments_core_release(String paymentIntentId) {
            Intrinsics.checkNotNullParameter(paymentIntentId, "paymentIntentId");
            return getApiUrl("payment_intents/%s/confirm", paymentIntentId);
        }

        public final /* synthetic */ String getCancelPaymentIntentSourceUrl$payments_core_release(String paymentIntentId) {
            Intrinsics.checkNotNullParameter(paymentIntentId, "paymentIntentId");
            return getApiUrl("payment_intents/%s/source_cancel", paymentIntentId);
        }

        public final /* synthetic */ String getRetrieveSetupIntentUrl$payments_core_release(String setupIntentId) {
            Intrinsics.checkNotNullParameter(setupIntentId, "setupIntentId");
            return getApiUrl("setup_intents/%s", setupIntentId);
        }

        public final /* synthetic */ String getConfirmSetupIntentUrl$payments_core_release(String setupIntentId) {
            Intrinsics.checkNotNullParameter(setupIntentId, "setupIntentId");
            return getApiUrl("setup_intents/%s/confirm", setupIntentId);
        }

        public final /* synthetic */ String getCancelSetupIntentSourceUrl$payments_core_release(String setupIntentId) {
            Intrinsics.checkNotNullParameter(setupIntentId, "setupIntentId");
            return getApiUrl("setup_intents/%s/source_cancel", setupIntentId);
        }

        public final /* synthetic */ String getAddCustomerSourceUrl$payments_core_release(String customerId) {
            Intrinsics.checkNotNullParameter(customerId, "customerId");
            return getApiUrl("customers/%s/sources", customerId);
        }

        public final /* synthetic */ String getDeleteCustomerSourceUrl$payments_core_release(String customerId, String sourceId) {
            Intrinsics.checkNotNullParameter(customerId, "customerId");
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return getApiUrl("customers/%s/sources/%s", customerId, sourceId);
        }

        public final /* synthetic */ String getAttachPaymentMethodUrl$payments_core_release(String paymentMethodId) {
            Intrinsics.checkNotNullParameter(paymentMethodId, "paymentMethodId");
            return getApiUrl("payment_methods/%s/attach", paymentMethodId);
        }

        public final /* synthetic */ String getRetrieveCustomerUrl$payments_core_release(String customerId) {
            Intrinsics.checkNotNullParameter(customerId, "customerId");
            return getApiUrl("customers/%s", customerId);
        }

        public final /* synthetic */ String getRetrieveSourceApiUrl$payments_core_release(String sourceId) {
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return getApiUrl("sources/%s", sourceId);
        }

        public final /* synthetic */ String getRetrieveTokenApiUrl$payments_core_release(String tokenId) {
            Intrinsics.checkNotNullParameter(tokenId, "tokenId");
            return getApiUrl("tokens/%s", tokenId);
        }

        public final /* synthetic */ String getIssuingCardPinUrl$payments_core_release(String cardId) {
            Intrinsics.checkNotNullParameter(cardId, "cardId");
            return getApiUrl("issuing/cards/%s/pin", cardId);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getApiUrl(String path, Object... args) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.ENGLISH;
            Object[] copyOf = Arrays.copyOf(args, args.length);
            String format = String.format(locale, path, Arrays.copyOf(copyOf, copyOf.length));
            Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
            return getApiUrl(format);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getApiUrl(String path) {
            return Intrinsics.stringPlus("https://api.stripe.com/v1/", path);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getEdgeUrl(String path) {
            return Intrinsics.stringPlus("https://api.stripe.com/edge-internal/", path);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, List<String>> createExpandParam(List<String> expandFields) {
            if (expandFields.isEmpty()) {
                expandFields = null;
            }
            Map<String, List<String>> mapOf = expandFields != null ? MapsKt.mapOf(TuplesKt.to("expand", expandFields)) : null;
            return mapOf == null ? MapsKt.emptyMap() : mapOf;
        }
    }
}
