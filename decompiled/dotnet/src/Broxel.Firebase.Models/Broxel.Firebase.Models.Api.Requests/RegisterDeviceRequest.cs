using System.Text.Json.Serialization;

namespace Broxel.Firebase.Models.Api.Requests;

public record RegisterDeviceRequest([property: JsonPropertyName("fcmToken")] string FcmToken, [property: JsonPropertyName("fid")] string Fid, [property: JsonPropertyName("externalUserId")] string ExternalUserId);
