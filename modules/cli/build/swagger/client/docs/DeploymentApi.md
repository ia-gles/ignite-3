# DeploymentApi

All URIs are relative to *http://localhost:10300*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deployUnit**](DeploymentApi.md#deployUnit) | **POST** /management/v1/deployment/units/{unitId}/{unitVersion} | Deploy unit |
| [**deployZipUnit**](DeploymentApi.md#deployZipUnit) | **POST** /management/v1/deployment/units/zip/{unitId}/{unitVersion} | Deploy unit with folders structure in zip. |
| [**listClusterStatuses**](DeploymentApi.md#listClusterStatuses) | **GET** /management/v1/deployment/cluster/units | Get cluster unit statuses |
| [**listClusterStatusesByUnit**](DeploymentApi.md#listClusterStatusesByUnit) | **GET** /management/v1/deployment/cluster/units/{unitId} | Get specific cluster unit statuses |
| [**listNodeStatuses**](DeploymentApi.md#listNodeStatuses) | **GET** /management/v1/deployment/node/units | Get node unit statuses |
| [**listNodeStatusesByUnit**](DeploymentApi.md#listNodeStatusesByUnit) | **GET** /management/v1/deployment/node/units/{unitId} | Get specific node unit statuses |
| [**undeployUnit**](DeploymentApi.md#undeployUnit) | **DELETE** /management/v1/deployment/units/{unitId}/{unitVersion} | Undeploy unit |


<a id="deployUnit"></a>
# **deployUnit**
> Boolean deployUnit(unitId, unitVersion, unitContent, deployMode, initialNodes)

Deploy unit

Deploys provided unit to the cluster.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.DeploymentApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    DeploymentApi apiInstance = new DeploymentApi(defaultClient);
    String unitId = "unitId_example"; // String | 
    String unitVersion = "unitVersion_example"; // String | 
    List<File> unitContent = Arrays.asList(); // List<File> | The code to deploy.
    DeployMode deployMode = new DeployMode(); // DeployMode | 
    List<String> initialNodes = Arrays.asList(); // List<String> | 
    try {
      Boolean result = apiInstance.deployUnit(unitId, unitVersion, unitContent, deployMode, initialNodes);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DeploymentApi#deployUnit");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **unitId** | **String**|  | |
| **unitVersion** | **String**|  | |
| **unitContent** | **List&lt;File&gt;**| The code to deploy. | |
| **deployMode** | [**DeployMode**](.md)|  | [optional] |
| **initialNodes** | [**List&lt;String&gt;**](String.md)|  | [optional] |

### Return type

**Boolean**

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Unit deployed successfully. |  -  |
| **409** | Unit with same identifier and version is already deployed. |  -  |
| **500** | Internal error. |  -  |

<a id="deployZipUnit"></a>
# **deployZipUnit**
> Boolean deployZipUnit(unitId, unitVersion, unitContent, deployMode, initialNodes)

Deploy unit with folders structure in zip.

Deploys provided unit in zip file to the cluster with folders structure.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.DeploymentApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    DeploymentApi apiInstance = new DeploymentApi(defaultClient);
    String unitId = "unitId_example"; // String | 
    String unitVersion = "unitVersion_example"; // String | 
    List<File> unitContent = Arrays.asList(); // List<File> | The zip file with unit content to deploy.
    DeployMode deployMode = new DeployMode(); // DeployMode | 
    List<String> initialNodes = Arrays.asList(); // List<String> | 
    try {
      Boolean result = apiInstance.deployZipUnit(unitId, unitVersion, unitContent, deployMode, initialNodes);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DeploymentApi#deployZipUnit");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **unitId** | **String**|  | |
| **unitVersion** | **String**|  | |
| **unitContent** | **List&lt;File&gt;**| The zip file with unit content to deploy. | |
| **deployMode** | [**DeployMode**](.md)|  | [optional] |
| **initialNodes** | [**List&lt;String&gt;**](String.md)|  | [optional] |

### Return type

**Boolean**

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Unit deployed successfully. |  -  |
| **409** | Unit with same identifier and version is already deployed. |  -  |
| **400** | Deployment unit with unzip supports only single zip file. |  -  |
| **500** | Internal error. |  -  |

<a id="listClusterStatuses"></a>
# **listClusterStatuses**
> List&lt;UnitStatus&gt; listClusterStatuses(statuses)

Get cluster unit statuses

Cluster unit statuses.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.DeploymentApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    DeploymentApi apiInstance = new DeploymentApi(defaultClient);
    List<DeploymentStatus> statuses = Arrays.asList(); // List<DeploymentStatus> | 
    try {
      List<UnitStatus> result = apiInstance.listClusterStatuses(statuses);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DeploymentApi#listClusterStatuses");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **statuses** | [**List&lt;DeploymentStatus&gt;**](DeploymentStatus.md)|  | [optional] |

### Return type

[**List&lt;UnitStatus&gt;**](UnitStatus.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | All statuses returned successfully. |  -  |
| **500** | Internal error. |  -  |

<a id="listClusterStatusesByUnit"></a>
# **listClusterStatusesByUnit**
> List&lt;UnitStatus&gt; listClusterStatusesByUnit(unitId, version, statuses)

Get specific cluster unit statuses

Cluster unit statuses by unit.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.DeploymentApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    DeploymentApi apiInstance = new DeploymentApi(defaultClient);
    String unitId = "unitId_example"; // String | 
    String version = "version_example"; // String | 
    List<DeploymentStatus> statuses = Arrays.asList(); // List<DeploymentStatus> | 
    try {
      List<UnitStatus> result = apiInstance.listClusterStatusesByUnit(unitId, version, statuses);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DeploymentApi#listClusterStatusesByUnit");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **unitId** | **String**|  | |
| **version** | **String**|  | [optional] |
| **statuses** | [**List&lt;DeploymentStatus&gt;**](DeploymentStatus.md)|  | [optional] |

### Return type

[**List&lt;UnitStatus&gt;**](UnitStatus.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | All statuses returned successfully. |  -  |
| **500** | Internal error. |  -  |

<a id="listNodeStatuses"></a>
# **listNodeStatuses**
> List&lt;UnitStatus&gt; listNodeStatuses(statuses)

Get node unit statuses

Returns a list of unit statuses per node.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.DeploymentApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    DeploymentApi apiInstance = new DeploymentApi(defaultClient);
    List<DeploymentStatus> statuses = Arrays.asList(); // List<DeploymentStatus> | 
    try {
      List<UnitStatus> result = apiInstance.listNodeStatuses(statuses);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DeploymentApi#listNodeStatuses");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **statuses** | [**List&lt;DeploymentStatus&gt;**](DeploymentStatus.md)|  | [optional] |

### Return type

[**List&lt;UnitStatus&gt;**](UnitStatus.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | All statuses were returned successfully. |  -  |
| **500** | Internal error. |  -  |

<a id="listNodeStatusesByUnit"></a>
# **listNodeStatusesByUnit**
> List&lt;UnitStatus&gt; listNodeStatusesByUnit(unitId, version, statuses)

Get specific node unit statuses

Returns a list of node unit statuses by unit.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.DeploymentApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    DeploymentApi apiInstance = new DeploymentApi(defaultClient);
    String unitId = "unitId_example"; // String | 
    String version = "version_example"; // String | 
    List<DeploymentStatus> statuses = Arrays.asList(); // List<DeploymentStatus> | 
    try {
      List<UnitStatus> result = apiInstance.listNodeStatusesByUnit(unitId, version, statuses);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DeploymentApi#listNodeStatusesByUnit");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **unitId** | **String**|  | |
| **version** | **String**|  | [optional] |
| **statuses** | [**List&lt;DeploymentStatus&gt;**](DeploymentStatus.md)|  | [optional] |

### Return type

[**List&lt;UnitStatus&gt;**](UnitStatus.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | All statuses returned successfully. |  -  |
| **500** | Internal error. |  -  |

<a id="undeployUnit"></a>
# **undeployUnit**
> Boolean undeployUnit(unitId, unitVersion)

Undeploy unit

Undeploys the unit with provided unitId and unitVersion.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.DeploymentApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    DeploymentApi apiInstance = new DeploymentApi(defaultClient);
    String unitId = "unitId_example"; // String | 
    String unitVersion = "unitVersion_example"; // String | 
    try {
      Boolean result = apiInstance.undeployUnit(unitId, unitVersion);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DeploymentApi#undeployUnit");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **unitId** | **String**|  | |
| **unitVersion** | **String**|  | |

### Return type

**Boolean**

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Unit undeployed successfully. |  -  |
| **404** | Unit with provided identifier and version does not exist. |  -  |
| **500** | Internal error. |  -  |

