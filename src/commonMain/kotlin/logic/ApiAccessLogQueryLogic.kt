package logic

import controller.admin.log.dto.ApiAccessLogVO
import dto.PageResponse
import model.ApiAccessLog
import table.ApiAccessLogTable
import neton.database.dsl.*
import neton.core.annotations.Logic

@Logic
class ApiAccessLogQueryLogic {
    suspend fun page(
        pageNo: Int = 1,
        pageSize: Int = 10,
        userId: Long? = null,
        applicationName: String? = null,
        requestUrl: String? = null,
        resultCode: Int? = null
    ): PageResponse<ApiAccessLogVO> {
        val result = ApiAccessLogTable.query {
            where {
                and(
                    whenPresent(userId) { ApiAccessLog::userId eq it },
                    whenNotBlank(applicationName) { ApiAccessLog::applicationName like "%$it%" },
                    whenNotBlank(requestUrl) { ApiAccessLog::requestUrl like "%$it%" },
                    whenPresent(resultCode) { ApiAccessLog::resultCode eq it }
                )
            }
            orderBy(ApiAccessLog::id.desc())
        }.page(pageNo, pageSize)

        return PageResponse(
            list = result.items.map { it.toVO() },
            total = result.total,
            page = pageNo,
            size = pageSize,
            totalPages = if (pageSize > 0) ((result.total + pageSize - 1) / pageSize).toInt() else 0
        )
    }

    suspend fun get(id: Long): ApiAccessLog? {
        return ApiAccessLogTable.get(id)
    }

    private fun ApiAccessLog.toVO() = ApiAccessLogVO(
        id = id,
        userId = userId,
        requestMethod = requestMethod,
        requestUrl = requestUrl,
        duration = duration,
        resultCode = resultCode,
        createdAt = createdAt
    )
}
