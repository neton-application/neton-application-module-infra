package controller.admin.log

import controller.admin.log.dto.ApiAccessLogVO
import dto.PageResponse
import logic.ApiAccessLogQueryLogic
import model.ApiAccessLog

import neton.core.annotations.Controller
import neton.core.annotations.Get
import neton.core.annotations.PathVariable
import neton.core.annotations.Permission
import neton.core.annotations.Query

@Controller("/infra/api-access-log")
class ApiAccessLogController(
    private val queries: ApiAccessLogQueryLogic
) {

    @Get("/page")
    @Permission("infra:api-access-log:query")
    suspend fun page(
        @Query pageNo: Int = 1,
        @Query pageSize: Int = 10,
        @Query userId: Long? = null,
        @Query applicationName: String? = null,
        @Query requestUrl: String? = null,
        @Query resultCode: Int? = null
    ): PageResponse<ApiAccessLogVO> =
        queries.page(pageNo, pageSize, userId, applicationName, requestUrl, resultCode)

    @Get("/get/{id}")
    @Permission("infra:api-access-log:query")
    suspend fun get(@PathVariable id: Long): ApiAccessLog? = queries.get(id)
}
