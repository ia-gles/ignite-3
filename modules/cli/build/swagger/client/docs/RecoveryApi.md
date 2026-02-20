# RecoveryApi

All URIs are relative to *http://localhost:10300*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getGlobalPartitionStates**](RecoveryApi.md#getGlobalPartitionStates) | **GET** /management/v1/recovery/state/global |  |
| [**getLocalPartitionStates**](RecoveryApi.md#getLocalPartitionStates) | **GET** /management/v1/recovery/state/local |  |
| [**getZoneGlobalPartitionStates**](RecoveryApi.md#getZoneGlobalPartitionStates) | **GET** /management/v1/recovery/zone/state/global |  |
| [**getZoneLocalPartitionStates**](RecoveryApi.md#getZoneLocalPartitionStates) | **GET** /management/v1/recovery/zone/state/local |  |
| [**migrate**](RecoveryApi.md#migrate) | **POST** /management/v1/recovery/cluster/migrate |  |
| [**resetCluster**](RecoveryApi.md#resetCluster) | **POST** /management/v1/recovery/cluster/reset |  |
| [**resetPartitions**](RecoveryApi.md#resetPartitions) | **POST** /management/v1/recovery/partitions/reset |  |
| [**resetZonePartitions**](RecoveryApi.md#resetZonePartitions) | **POST** /management/v1/recovery/zone/partitions/reset |  |
| [**restartPartitions**](RecoveryApi.md#restartPartitions) | **POST** /management/v1/recovery/partitions/restart |  |
| [**restartPartitionsWithCleanup**](RecoveryApi.md#restartPartitionsWithCleanup) | **POST** /management/v1/recovery/partitions/restartWithCleanup |  |
| [**restartZonePartitions**](RecoveryApi.md#restartZonePartitions) | **POST** /management/v1/recovery/zone/partitions/restart |  |
| [**restartZonePartitionsWithCleanup**](RecoveryApi.md#restartZonePartitionsWithCleanup) | **POST** /management/v1/recovery/zone/partitions/restartWithCleanup |  |


<a id="getGlobalPartitionStates"></a>
# **getGlobalPartitionStates**
> GlobalPartitionStatesResponse getGlobalPartitionStates(zoneNames, partitionIds)



Returns global partition states.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.RecoveryApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    RecoveryApi apiInstance = new RecoveryApi(defaultClient);
    List<String> zoneNames = Arrays.asList(); // List<String> | 
    List<Integer> partitionIds = Arrays.asList(); // List<Integer> | 
    try {
      GlobalPartitionStatesResponse result = apiInstance.getGlobalPartitionStates(zoneNames, partitionIds);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling RecoveryApi#getGlobalPartitionStates");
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
| **zoneNames** | [**List&lt;String&gt;**](String.md)|  | [optional] |
| **partitionIds** | [**List&lt;Integer&gt;**](Integer.md)|  | [optional] |

### Return type

[**GlobalPartitionStatesResponse**](GlobalPartitionStatesResponse.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Partition states returned. |  -  |
| **500** | Internal error. |  -  |
| **400** | Bad request. |  -  |

<a id="getLocalPartitionStates"></a>
# **getLocalPartitionStates**
> LocalPartitionStatesResponse getLocalPartitionStates(zoneNames, nodeNames, partitionIds)



Returns local partition states.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.RecoveryApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    RecoveryApi apiInstance = new RecoveryApi(defaultClient);
    List<String> zoneNames = Arrays.asList(); // List<String> | 
    List<String> nodeNames = Arrays.asList(); // List<String> | 
    List<Integer> partitionIds = Arrays.asList(); // List<Integer> | 
    try {
      LocalPartitionStatesResponse result = apiInstance.getLocalPartitionStates(zoneNames, nodeNames, partitionIds);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling RecoveryApi#getLocalPartitionStates");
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
| **zoneNames** | [**List&lt;String&gt;**](String.md)|  | [optional] |
| **nodeNames** | [**List&lt;String&gt;**](String.md)|  | [optional] |
| **partitionIds** | [**List&lt;Integer&gt;**](Integer.md)|  | [optional] |

### Return type

[**LocalPartitionStatesResponse**](LocalPartitionStatesResponse.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Partition states returned. |  -  |
| **500** | Internal error. |  -  |
| **400** | Bad request. |  -  |

<a id="getZoneGlobalPartitionStates"></a>
# **getZoneGlobalPartitionStates**
> GlobalZonePartitionStatesResponse getZoneGlobalPartitionStates(zoneNames, partitionIds)



Returns global zone partition states.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.RecoveryApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    RecoveryApi apiInstance = new RecoveryApi(defaultClient);
    List<String> zoneNames = Arrays.asList(); // List<String> | 
    List<Integer> partitionIds = Arrays.asList(); // List<Integer> | 
    try {
      GlobalZonePartitionStatesResponse result = apiInstance.getZoneGlobalPartitionStates(zoneNames, partitionIds);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling RecoveryApi#getZoneGlobalPartitionStates");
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
| **zoneNames** | [**List&lt;String&gt;**](String.md)|  | [optional] |
| **partitionIds** | [**List&lt;Integer&gt;**](Integer.md)|  | [optional] |

### Return type

[**GlobalZonePartitionStatesResponse**](GlobalZonePartitionStatesResponse.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Zone partition states returned. |  -  |
| **500** | Internal error. |  -  |
| **400** | Bad request. |  -  |

<a id="getZoneLocalPartitionStates"></a>
# **getZoneLocalPartitionStates**
> LocalZonePartitionStatesResponse getZoneLocalPartitionStates(zoneNames, nodeNames, partitionIds)



Returns local zone partition states.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.RecoveryApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    RecoveryApi apiInstance = new RecoveryApi(defaultClient);
    List<String> zoneNames = Arrays.asList(); // List<String> | 
    List<String> nodeNames = Arrays.asList(); // List<String> | 
    List<Integer> partitionIds = Arrays.asList(); // List<Integer> | 
    try {
      LocalZonePartitionStatesResponse result = apiInstance.getZoneLocalPartitionStates(zoneNames, nodeNames, partitionIds);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling RecoveryApi#getZoneLocalPartitionStates");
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
| **zoneNames** | [**List&lt;String&gt;**](String.md)|  | [optional] |
| **nodeNames** | [**List&lt;String&gt;**](String.md)|  | [optional] |
| **partitionIds** | [**List&lt;Integer&gt;**](Integer.md)|  | [optional] |

### Return type

[**LocalZonePartitionStatesResponse**](LocalZonePartitionStatesResponse.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Zone partition states returned. |  -  |
| **500** | Internal error. |  -  |
| **400** | Bad request. |  -  |

<a id="migrate"></a>
# **migrate**
> migrate(migrateRequest)



Migrates nodes from old cluster to new (repaired) cluster.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.RecoveryApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    RecoveryApi apiInstance = new RecoveryApi(defaultClient);
    MigrateRequest migrateRequest = new MigrateRequest(); // MigrateRequest | 
    try {
      apiInstance.migrate(migrateRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling RecoveryApi#migrate");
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
| **migrateRequest** | [**MigrateRequest**](MigrateRequest.md)|  | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Migration initiated. |  -  |
| **500** | Internal error. |  -  |
| **400** | Bad request. |  -  |

<a id="resetCluster"></a>
# **resetCluster**
> resetCluster(resetClusterRequest)



Initiates cluster reset to repair CMG/Metastorage group/both.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.RecoveryApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    RecoveryApi apiInstance = new RecoveryApi(defaultClient);
    ResetClusterRequest resetClusterRequest = new ResetClusterRequest(); // ResetClusterRequest | 
    try {
      apiInstance.resetCluster(resetClusterRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling RecoveryApi#resetCluster");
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
| **resetClusterRequest** | [**ResetClusterRequest**](ResetClusterRequest.md)|  | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Cluster reset initiated. |  -  |
| **500** | Internal error. |  -  |
| **400** | Bad request. |  -  |

<a id="resetPartitions"></a>
# **resetPartitions**
> resetPartitions(resetPartitionsRequest)



Updates assignments of partitions in a forced manner, allowing for the recovery of raft groups with lost majorities.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.RecoveryApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    RecoveryApi apiInstance = new RecoveryApi(defaultClient);
    ResetPartitionsRequest resetPartitionsRequest = new ResetPartitionsRequest(); // ResetPartitionsRequest | 
    try {
      apiInstance.resetPartitions(resetPartitionsRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling RecoveryApi#resetPartitions");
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
| **resetPartitionsRequest** | [**ResetPartitionsRequest**](ResetPartitionsRequest.md)|  | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Partition states reset. |  -  |
| **500** | Internal error. |  -  |
| **400** | Bad request. |  -  |

<a id="resetZonePartitions"></a>
# **resetZonePartitions**
> resetZonePartitions(resetZonePartitionsRequest)



Updates assignments of zone&#39;s partitions in a forced manner, allowing for the recovery of raft groups with lost majorities.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.RecoveryApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    RecoveryApi apiInstance = new RecoveryApi(defaultClient);
    ResetZonePartitionsRequest resetZonePartitionsRequest = new ResetZonePartitionsRequest(); // ResetZonePartitionsRequest | 
    try {
      apiInstance.resetZonePartitions(resetZonePartitionsRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling RecoveryApi#resetZonePartitions");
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
| **resetZonePartitionsRequest** | [**ResetZonePartitionsRequest**](ResetZonePartitionsRequest.md)|  | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Partition states reset. |  -  |
| **500** | Internal error. |  -  |
| **400** | Bad request. |  -  |

<a id="restartPartitions"></a>
# **restartPartitions**
> restartPartitions(restartPartitionsRequest)



Restarts replica service and raft group of passed partitions.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.RecoveryApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    RecoveryApi apiInstance = new RecoveryApi(defaultClient);
    RestartPartitionsRequest restartPartitionsRequest = new RestartPartitionsRequest(); // RestartPartitionsRequest | 
    try {
      apiInstance.restartPartitions(restartPartitionsRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling RecoveryApi#restartPartitions");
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
| **restartPartitionsRequest** | [**RestartPartitionsRequest**](RestartPartitionsRequest.md)|  | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Partitions restarted. |  -  |
| **500** | Internal error. |  -  |
| **400** | Bad request. |  -  |

<a id="restartPartitionsWithCleanup"></a>
# **restartPartitionsWithCleanup**
> restartPartitionsWithCleanup(restartPartitionsRequest)



Restarts replica service and raft group of passed partitions with cleaning up of the storage.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.RecoveryApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    RecoveryApi apiInstance = new RecoveryApi(defaultClient);
    RestartPartitionsRequest restartPartitionsRequest = new RestartPartitionsRequest(); // RestartPartitionsRequest | 
    try {
      apiInstance.restartPartitionsWithCleanup(restartPartitionsRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling RecoveryApi#restartPartitionsWithCleanup");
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
| **restartPartitionsRequest** | [**RestartPartitionsRequest**](RestartPartitionsRequest.md)|  | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Partitions restarted. |  -  |
| **500** | Internal error. |  -  |
| **400** | Bad request. |  -  |

<a id="restartZonePartitions"></a>
# **restartZonePartitions**
> restartZonePartitions(restartZonePartitionsRequest)



Restarts replica service and raft group of passed zone partitions.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.RecoveryApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    RecoveryApi apiInstance = new RecoveryApi(defaultClient);
    RestartZonePartitionsRequest restartZonePartitionsRequest = new RestartZonePartitionsRequest(); // RestartZonePartitionsRequest | 
    try {
      apiInstance.restartZonePartitions(restartZonePartitionsRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling RecoveryApi#restartZonePartitions");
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
| **restartZonePartitionsRequest** | [**RestartZonePartitionsRequest**](RestartZonePartitionsRequest.md)|  | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Zone partitions restarted. |  -  |
| **500** | Internal error. |  -  |
| **400** | Bad request. |  -  |

<a id="restartZonePartitionsWithCleanup"></a>
# **restartZonePartitionsWithCleanup**
> restartZonePartitionsWithCleanup(restartZonePartitionsRequest)



Restarts replica service and raft group of passed zone partitions with cleaning up of the storage.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.RecoveryApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    RecoveryApi apiInstance = new RecoveryApi(defaultClient);
    RestartZonePartitionsRequest restartZonePartitionsRequest = new RestartZonePartitionsRequest(); // RestartZonePartitionsRequest | 
    try {
      apiInstance.restartZonePartitionsWithCleanup(restartZonePartitionsRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling RecoveryApi#restartZonePartitionsWithCleanup");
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
| **restartZonePartitionsRequest** | [**RestartZonePartitionsRequest**](RestartZonePartitionsRequest.md)|  | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Zone partitions restarted. |  -  |
| **500** | Internal error. |  -  |
| **400** | Bad request. |  -  |

