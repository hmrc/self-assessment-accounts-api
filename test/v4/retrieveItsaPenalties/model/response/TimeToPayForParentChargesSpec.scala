/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package v4.retrieveItsaPenalties.model.response

import api.utils.UnitSpec
import play.api.libs.json.*
import v4.retrieveItsaPenalties.model.response.RetrieveItsaPenaltiesFixture.timeToPayForParentChargesModel

class TimeToPayForParentChargesSpec extends UnitSpec {

  val downstreamJson: JsValue = Json.parse(
    """
      |{
      |  "ttpForParent": true,
      |  "ttpStartDateForParent": "2024-12-15",
      |  "ttpEndDateForParent": "2025-06-15"
      |}
    """.stripMargin
  )

  val mtdJson: JsValue = Json.parse(
    """
      |{
      |  "parentChargeIndicator": true,
      |  "startDate": "2024-12-15",
      |  "endDate": "2025-06-15"
      |}
    """.stripMargin
  )

  "TimeToPayForParentCharges" should {
    "successfully read from valid json" in {
      downstreamJson.as[TimeToPayForParentCharges] shouldBe timeToPayForParentChargesModel
    }

    "successfully read from empty json" in {
      JsObject.empty.as[TimeToPayForParentCharges] shouldBe TimeToPayForParentCharges.empty
    }

    "fail to read from invalid json" in {
      Json.parse("""{"ttpForParent": 1}""").validate[TimeToPayForParentCharges] shouldBe a[JsError]
    }

    "successfully write to valid json" in {
      Json.toJson(timeToPayForParentChargesModel) shouldBe mtdJson
    }
  }

}
