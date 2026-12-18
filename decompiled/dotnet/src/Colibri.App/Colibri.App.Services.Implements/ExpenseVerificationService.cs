using System;
using System.Net.Http;
using System.Net.Http.Headers;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Helpers;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Services.Contracts;
using Colibri.Models.Requests;
using Colibri.Models.Responses;
using Newtonsoft.Json;

namespace Colibri.App.Services.Implements;

public class ExpenseVerificationService(ILogService logService) : IExpenseVerificationService
{
	private readonly ILogService _logService = logService;

	private readonly ColibriClientService _colibriClientService = ServiceLocator.GetService<ColibriClientService>();

	public async Task<DataColibri<ExpenseVerificationResponse>> SaveExpenseForVerificationAsync(ExpenseVerificationRequest request)
	{
		DataColibri<ExpenseVerificationResponse> response = new DataColibri<ExpenseVerificationResponse>();
		try
		{
			string value = Convert.ToBase64String(request.FileData ?? Array.Empty<byte>());
			using MultipartFormDataContent formData = new MultipartFormDataContent();
			formData.Add(CreateFormField(request.FileName, "FileName"));
			formData.Add(CreateFormField(value, "FileData"));
			formData.Add(CreateFormField(request.ContentType, "ContentType"));
			formData.Add(CreateFormField(request.AccountNumber, "AccountNumber"));
			formData.Add(CreateFormField(request.ProcessorTransactionId.ToString(), "ProcessorTransactionId"));
			formData.Add(CreateFormField(request.Date?.ToString("o"), "Date"));
			formData.Add(CreateFormField(request.Amount.ToString(), "Amount"));
			HttpClient httpClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string text = "/Movements/SaveExpenseVerification";
			_logService.LogInformation("SaveExpenseForVerificationAsync", $"Se envió petición: {"SaveExpenseForVerificationAsync"}. Archivo: {request.FileName}; Tipo: {request.ContentType}; Tamaño: {request.FileData?.Length ?? 0} bytes.");
			using HttpResponseMessage result = await httpClient.PostAsync(text, formData);
			string text2 = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("SaveExpenseForVerificationAsync", "Respuesta para: SaveExpenseForVerificationAsync \nResponse: " + text2);
			if (result.IsSuccessStatusCode && !string.IsNullOrEmpty(text2) && JsonValidator.IsValidJson<DataColibri<ExpenseVerificationResponse>>(text2))
			{
				response = JsonConvert.DeserializeObject<DataColibri<ExpenseVerificationResponse>>(text2);
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("SaveExpenseForVerificationAsync", exception);
		}
		return response;
	}

	private static StringContent CreateFormField(string value, string name)
	{
		StringContent stringContent = new StringContent(value ?? string.Empty);
		stringContent.Headers.ContentDisposition = new ContentDispositionHeaderValue("form-data")
		{
			Name = "\"" + name + "\""
		};
		return stringContent;
	}
}
