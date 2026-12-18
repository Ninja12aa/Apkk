using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Models.Security;
using IdentityModel.Client;
using Microsoft.Extensions.Configuration;

namespace Colibri.App.Services;

public class SsoTokenClient(ILogService logService, IConfiguration configuration)
{
	private readonly ILogService _logService = logService;

	private readonly IConfiguration _configuration = configuration;

	public async Task<ResponseBaseSso> GetSSOTokenAsync(GetTokenRequest model = null)
	{
		ResponseBaseSso response = new ResponseBaseSso();
		try
		{
			using HttpClient client = new HttpClient();
			PasswordTokenRequest passwordTokenRequest = new PasswordTokenRequest
			{
				Address = _configuration["SSOConfig:TokenClient:Address"],
				ClientId = _configuration["SSOConfig:TokenClient:ClientId"],
				ClientSecret = _configuration["SSOConfig:TokenClient:ClientSecret"],
				Scope = _configuration["SSOConfig:TokenClient:Scope"],
				UserName = _configuration["SSOConfig:TokenClient:UserName"],
				Password = _configuration["SSOConfig:TokenClient:UserSecret"]
			};
			if (model.Parameters.Count > 0)
			{
				foreach (KeyValuePair<string, string> parameter in model.Parameters)
				{
					passwordTokenRequest.Parameters.Add(parameter.Key, parameter.Value);
				}
			}
			TokenResponse tokenResponse = await client.RequestPasswordTokenAsync(passwordTokenRequest);
			if (!tokenResponse.IsError && !string.IsNullOrEmpty(tokenResponse.AccessToken))
			{
				response.Success = true;
				response.BearerToken = tokenResponse.AccessToken;
				response.ErrorMessage = string.Empty;
			}
			else
			{
				response.ErrorMessage = tokenResponse.Error;
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("GetSSOTokenAsync", exception);
		}
		return response;
	}
}
