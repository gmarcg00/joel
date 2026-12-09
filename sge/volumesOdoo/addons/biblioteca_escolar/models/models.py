# -*- coding: utf-8 -*-

# from odoo import models, fields, api


# class biblioteca_escolar(models.Model):
#     _name = 'biblioteca_escolar.biblioteca_escolar'
#     _description = 'biblioteca_escolar.biblioteca_escolar'

#     name = fields.Char()
#     value = fields.Integer()
#     value2 = fields.Float(compute="_value_pc", store=True)
#     description = fields.Text()
#
#     @api.depends('value')
#     def _value_pc(self):
#         for record in self:
#             record.value2 = float(record.value) / 100

from . import autor
from . import libro
from . import ejemplar
from . import estudiante
from . import prestamo