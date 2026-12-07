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
import v4.retrieveItsaPenalties.model.response.RetrieveItsaPenaltiesFixture.informalStandoverDatesModel

class InformalStandoverDatesSpec extends UnitSpec {

  val downstreamJson: JsValue = Json.parse(
    """
      |{
      |  "informalStandoverStartDate": "2025-01-15",
      |  "informalStandoverEndDate": "2025-03-15"
      |}
    """.stripMargin
  )

  val mtdJson: JsValue = Json.parse(
    """
      |{
      |  "startDate": "2025-01-15",
      |  "endDate": "2025-03-15"
      |}
    """.stripMargin
  )

  "InformalStandoverDates" should {
    "successfully read from valid json" in {
      downstreamJson.as[InformalStandoverDates] shouldBe informalStandoverDatesModel
    }

    "successfully read from empty json" in {
      JsObject.empty.as[InformalStandoverDates] shouldBe InformalStandoverDates.empty
    }

    "fail to read from invalid json" in {
      Json.parse("""{"informalStandoverStartDate": 1}""").validate[InformalStandoverDates] shouldBe a[JsError]
    }

    "successfully write to valid json" in {
      Json.toJson(informalStandoverDatesModel) shouldBe mtdJson
    }
  }

}
