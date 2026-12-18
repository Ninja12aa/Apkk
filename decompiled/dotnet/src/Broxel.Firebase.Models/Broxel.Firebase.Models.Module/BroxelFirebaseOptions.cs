using System.Collections.Generic;

namespace Broxel.Firebase.Models.Module;

public record BroxelFirebaseOptions(string BaseUrl, string AuthorizationKey, Dictionary<string, string>? AdditionalHeaders = null);
