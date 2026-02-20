# ClusterConfigurationApi

All URIs are relative to *http://localhost:10300*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getClusterConfiguration**](ClusterConfigurationApi.md#getClusterConfiguration) | **GET** /management/v1/configuration/cluster | Get cluster configuration |
| [**getClusterConfigurationByPath**](ClusterConfigurationApi.md#getClusterConfigurationByPath) | **GET** /management/v1/configuration/cluster/{path} | Get configuration represented by path |
| [**updateClusterConfiguration**](ClusterConfigurationApi.md#updateClusterConfiguration) | **PATCH** /management/v1/configuration/cluster | Update cluster configuration |


<a id="getClusterConfiguration"></a>
# **getClusterConfiguration**
> String getClusterConfiguration()

Get cluster configuration

Gets the current configuration of the cluster. The configuration is returned in HOCON format.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.ClusterConfigurationApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    ClusterConfigurationApi apiInstance = new ClusterConfigurationApi(defaultClient);
    try {
      String result = apiInstance.getClusterConfiguration();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ClusterConfigurationApi#getClusterConfiguration");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

**String**

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Received cluster configuration. |  -  |
| **500** | Internal error. |  -  |
| **400** | Incorrect configuration. |  -  |
| **404** | Configuration not found. Most likely, the cluster is not initialized. |  -  |

<a id="getClusterConfigurationByPath"></a>
# **getClusterConfigurationByPath**
> String getClusterConfigurationByPath(path)

Get configuration represented by path

Gets the configuration on the specific path. Configuration is in HOCON format

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.ClusterConfigurationApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    ClusterConfigurationApi apiInstance = new ClusterConfigurationApi(defaultClient);
    String path = "path_example"; // String | Configuration tree address. For example: `element.subelement`.
    try {
      String result = apiInstance.getClusterConfigurationByPath(path);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ClusterConfigurationApi#getClusterConfigurationByPath");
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
| **path** | **String**| Configuration tree address. For example: &#x60;element.subelement&#x60;. | |

### Return type

**String**

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Configuration of the cluster on the specified path. |  -  |
| **500** | Internal error. |  -  |
| **400** | Incorrect configuration. |  -  |
| **404** | Configuration not found. Most likely, the cluster is not initialized. |  -  |

<a id="updateClusterConfiguration"></a>
# **updateClusterConfiguration**
> updateClusterConfiguration(body)

Update cluster configuration

Updates cluster configuration. New configuration should be provided in HOCON format.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.ClusterConfigurationApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    ClusterConfigurationApi apiInstance = new ClusterConfigurationApi(defaultClient);
    String body = "body_example"; // String | The cluster configuration to update.
    try {
      apiInstance.updateClusterConfiguration(body);
    } catch (ApiException e) {
      System.err.println("Exception when calling ClusterConfigurationApi#updateClusterConfiguration");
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
| **body** | **String**| The cluster configuration to update. | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: text/plain
 - **Accept**: application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Configuration updated. |  -  |
| **500** | Internal error. |  -  |
| **400** | Incorrect configuration. |  -  |
| **404** | Configuration not found. Most likely, the cluster is not initialized. |  -  |
| **422** | Configuration parse error. |  -  |

