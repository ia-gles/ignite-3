# NodeConfigurationApi

All URIs are relative to *http://localhost:10300*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getNodeConfiguration**](NodeConfigurationApi.md#getNodeConfiguration) | **GET** /management/v1/configuration/node | Get node configuration |
| [**getNodeConfigurationByPath**](NodeConfigurationApi.md#getNodeConfigurationByPath) | **GET** /management/v1/configuration/node/{path} | Get configuration represented by path |
| [**updateNodeConfiguration**](NodeConfigurationApi.md#updateNodeConfiguration) | **PATCH** /management/v1/configuration/node | Update node configuration |


<a id="getNodeConfiguration"></a>
# **getNodeConfiguration**
> String getNodeConfiguration()

Get node configuration

Gets node configuration in HOCON format.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.NodeConfigurationApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    NodeConfigurationApi apiInstance = new NodeConfigurationApi(defaultClient);
    try {
      String result = apiInstance.getNodeConfiguration();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling NodeConfigurationApi#getNodeConfiguration");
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
| **200** | Full node configuration. |  -  |
| **500** | Internal error. |  -  |
| **400** | Incorrect configuration. |  -  |

<a id="getNodeConfigurationByPath"></a>
# **getNodeConfigurationByPath**
> String getNodeConfigurationByPath(path)

Get configuration represented by path

Gets a configuration of a specific node, in HOCON format.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.NodeConfigurationApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    NodeConfigurationApi apiInstance = new NodeConfigurationApi(defaultClient);
    String path = "path_example"; // String | Configuration tree address. For example: `element.subelement`.
    try {
      String result = apiInstance.getNodeConfigurationByPath(path);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling NodeConfigurationApi#getNodeConfigurationByPath");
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
| **200** | Returned node configuration. |  -  |
| **500** | Internal error. |  -  |
| **400** | Incorrect configuration. |  -  |

<a id="updateNodeConfiguration"></a>
# **updateNodeConfiguration**
> updateNodeConfiguration(body)

Update node configuration

Updates node configuration. New configuration should be provided in HOCON format.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.NodeConfigurationApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    NodeConfigurationApi apiInstance = new NodeConfigurationApi(defaultClient);
    String body = "body_example"; // String | The node configuration to update.
    try {
      apiInstance.updateNodeConfiguration(body);
    } catch (ApiException e) {
      System.err.println("Exception when calling NodeConfigurationApi#updateNodeConfiguration");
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
| **body** | **String**| The node configuration to update. | |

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
| **200** | Configuration successfully updated. |  -  |
| **500** | Internal error. |  -  |
| **400** | Incorrect configuration. |  -  |
| **405** | Configuration is read-only. |  -  |
| **422** | Configuration parse/apply error. |  -  |

