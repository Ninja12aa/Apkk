using System;
using System.Collections.Generic;
using System.Linq;
using Colibri.App.Helpers;
using Colibri.Models.Enums;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.ApplicationModel;

namespace Colibri.App.Models.DataBase;

public class AppUrlSettingsDefault
{
	private readonly Dictionary<string, string> UrlSettings;

	public AppUrlSettingsDefault()
	{
		UrlSettings = GetDefaults();
	}

	private static Dictionary<string, string> GetDefaults()
	{
		IConfiguration service = ServiceLocator.GetService<IConfiguration>();
		return new Dictionary<string, string>
		{
			{
				GetAppSettings.TokenBaseUrl.ToString(),
				service["ColibriConfig:Token"]
			},
			{
				GetAppSettings.SourceIntercom.ToString(),
				service["ColibriConfig:SourceIntercom"]
			},
			{
				GetAppSettings.BaseUrl.ToString(),
				service["ColibriConfig:BaseUrl"]
			},
			{
				GetAppSettings.SSO.ToString(),
				service["SSOConfig:UrlSSO"]
			},
			{
				GetAppSettings.TyC.ToString(),
				service["ColibriConfig:TyC"]
			},
			{
				GetAppSettings.Onboarding.ToString(),
				service["Onboarding"]
			},
			{
				GetAppSettings.Help.ToString(),
				service["ColibriConfig:Help"]
			},
			{
				GetAppSettings.SecureComponents.ToString(),
				service["SSOConfig:SecureComponents"]
			},
			{
				GetAppSettings.SignalR.ToString(),
				service["SignalRConfig:Host"]
			},
			{
				GetAppSettings.UrlAppStatus.ToString(),
				service["AppStatus:Url"]
			},
			{
				GetAppSettings.RecoverPassword.ToString(),
				service["SSOConfig:RecoverPassword"]
			},
			{
				GetAppSettings.OnbByProdK285.ToString(),
				service["OnboardingByProduct:OnbByProdK285"]
			},
			{
				GetAppSettings.OnbByProdK191.ToString(),
				service["OnboardingByProduct:OnbByProdK191"]
			},
			{
				GetAppSettings.OnbByProdK277.ToString(),
				service["OnboardingByProduct:OnbByProdK277"]
			},
			{
				GetAppSettings.OnbByProdBxlPay.ToString(),
				service["OnboardingByProduct:OnbByProdBxlPay"]
			},
			{
				GetAppSettings.OnbByProdUSA.ToString(),
				service["OnboardingByProduct:OnbByProdUSA"]
			},
			{
				GetAppSettings.LandingBxlPay.ToString(),
				service["OnboardingByProduct:LandingBxlPay"]
			},
			{
				GetAppSettings.WebPortalUrl.ToString(),
				service["ColibriConfig:WebPortalUrl"]
			},
			{
				GetAppSettings.UrlRepository.ToString(),
				service["Assets:UrlRepository"]
			},
			{
				GetAppSettings.Extension.ToString(),
				service["Assets:Extension"]
			},
			{
				GetAppSettings.ManagerBoomBaseUrl.ToString(),
				service["OnboardingServices:ManagerBoom:BaseUrl"]
			},
			{
				GetAppSettings.GetOtp.ToString(),
				service["OnboardingServices:ManagerBoom:GetOTP"]
			},
			{
				GetAppSettings.ValidateOTP.ToString(),
				service["OnboardingServices:ManagerBoom:ValidateOTP"]
			},
			{
				GetAppSettings.AffiliatedBusinesses.ToString(),
				service["ColibriConfig:AffiliatedBusinessesUrl"]
			},
			{
				GetAppSettings.Faqs.ToString(),
				service["ColibriConfig:FaqsUrl"]
			},
			{
				GetAppSettings.FFChangeStatusCardOn.ToString(),
				service["FFChangeStatusCardOn"]
			},
			{
				GetAppSettings.FFChangeNipOn.ToString(),
				service["FFChangeNipOn"]
			},
			{
				GetAppSettings.FFAddCardOn.ToString(),
				service["FFAddCardOn"]
			},
			{
				GetAppSettings.FFDetailCardOn.ToString(),
				service["FFDetailCardOn"]
			},
			{
				GetAppSettings.FFUpdateEmailOn.ToString(),
				service["FFUpdateEmailOn"]
			},
			{
				GetAppSettings.FFUpdatePhoneOn.ToString(),
				service["FFUpdatePhoneOn"]
			},
			{
				GetAppSettings.FFLastDateUpdateBalanceOn.ToString(),
				service["FFLastDateUpdateBalanceOn"]
			},
			{
				GetAppSettings.FFTransferC2COn.ToString(),
				service["FFTransferC2COn"]
			},
			{
				GetAppSettings.FFChatIntercom.ToString(),
				service["FFChatIntercomOn"]
			},
			{
				GetAppSettings.FFRetriesBalance.ToString(),
				service["FFRetriesBalance"]
			},
			{
				GetAppSettings.FFConfirmOrUpdateData.ToString(),
				service["FFConfirmOrUpdateData"]
			},
			{
				GetAppSettings.MinVersion.ToString(),
				AppInfo.Current.VersionString
			},
			{
				GetAppSettings.MinutesToNextUpdateSettings.ToString(),
				service["MinutesToNextUpdateSettings"]
			},
			{
				"NextDateToUpdate",
				DateTime.Now.ToString()
			}
		};
	}

	public IEnumerable<TAppUrlSettings> ConvertToTableDB()
	{
		List<TAppUrlSettings> list = new List<TAppUrlSettings>();
		if (UrlSettings.Count > 0)
		{
			list.AddRange(UrlSettings.Select((KeyValuePair<string, string> s) => new TAppUrlSettings
			{
				Key = s.Key,
				Value = s.Value
			}));
		}
		return list;
	}
}
