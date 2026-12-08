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

import play.api.libs.functional.syntax.*
import play.api.libs.json.*

case class TimeToPayForParentCharges(
    parentChargeIndicator: Option[Boolean],
    startDate: Option[String],
    endDate: Option[String]
)

object TimeToPayForParentCharges {

  val empty: TimeToPayForParentCharges = TimeToPayForParentCharges(None, None, None)

  implicit val reads: Reads[TimeToPayForParentCharges] = (
    (JsPath \ "ttpForParent").readNullable[Boolean] and
      (JsPath \ "ttpStartDateForParent").readNullable[String] and
      (JsPath \ "ttpEndDateForParent").readNullable[String]
  )(TimeToPayForParentCharges.apply)

  implicit val writes: OWrites[TimeToPayForParentCharges] = Json.writes[TimeToPayForParentCharges]
}
